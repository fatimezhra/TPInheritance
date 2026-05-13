import { useEffect, useState } from 'react';
import { addAbsence } from '../services/absenceService';
import { getEtudiants } from '../api/etudiantService';
import { getMatieres } from '../api/matiereService';

function AbsenceForm({ onAbsenceAdded }) {
  const [formData, setFormData] = useState({
    etudiantId: '',
    matiereId: '',
    dateAbsence: '',
    justifiee: false,
    motif: ''
  });
  
  const [etudiants, setEtudiants] = useState([]);
  const [matieres, setMatieres] = useState([]);
  const [loading, setLoading] = useState(false);
  const [erreur, setErreur] = useState(null);

  useEffect(() => {
    chargerEtudiantsEtMatieres();
  }, []);

  const chargerEtudiantsEtMatieres = async () => {
    try {
      const [etudiantsRes, matieresRes] = await Promise.all([
        getEtudiants(0, 100),
        getMatieres(0, 100)
      ]);
      setEtudiants(etudiantsRes.data.content || etudiantsRes.data);
      setMatieres(matieresRes.data.content || matieresRes.data);
    } catch (error) {
      console.error('Erreur lors du chargement des données:', error);
      setErreur('Erreur lors du chargement des étudiants et matières.');
    }
  };

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!formData.etudiantId || !formData.matiereId || !formData.dateAbsence) {
      setErreur('Veuillez remplir tous les champs obligatoires.');
      return;
    }

    try {
      setLoading(true);
      setErreur(null);

      // ✅ Transformation cruciale pour le backend Spring Boot (EAGER loading)
      const dataToSend = {
        dateAbsence: formData.dateAbsence, // Correspond à a1_0.date_absence
        justifiee: formData.justifiee,
        motif: formData.motif,
        // On envoie des objets pour les relations @ManyToOne
        etudiant: { id: parseInt(formData.etudiantId) },
        matiere: { id: parseInt(formData.matiereId) }
      };

      await addAbsence(dataToSend);

      // Réinitialiser le formulaire après succès
      setFormData({
        etudiantId: '',
        matiereId: '',
        dateAbsence: '',
        justifiee: false,
        motif: ''
      });

      if (onAbsenceAdded) {
        onAbsenceAdded();
      }
      
      alert('Absence ajoutée avec succès !');
    } catch (error) {
      console.error('Erreur lors de l\'ajout:', error);
      // Log détaillé pour voir si le backend renvoie un message précis
      if (error.response && error.response.data) {
        console.log("Détail de l'erreur 500:", error.response.data);
      }
      setErreur('Erreur lors de l\'ajout de l\'absence (Vérifiez le format des données).');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mt-4">
      <h3 className="mb-4">Ajouter une absence</h3>

      {erreur && <div className="alert alert-danger">{erreur}</div>}

      <form onSubmit={handleSubmit} className="card p-4 shadow-sm">
        <div className="row">
          <div className="col-md-6 mb-3">
            <label htmlFor="etudiantId" className="form-label">Étudiant *</label>
            <select
              id="etudiantId"
              name="etudiantId"
              className="form-select"
              value={formData.etudiantId}
              onChange={handleChange}
              required
            >
              <option value="">Sélectionner un étudiant</option>
              {etudiants.map(etudiant => (
                <option key={etudiant.id} value={etudiant.id}>
                  {etudiant.nom} {etudiant.prenom} ({etudiant.cne})
                </option>
              ))}
            </select>
          </div>

          <div className="col-md-6 mb-3">
            <label htmlFor="matiereId" className="form-label">Matière *</label>
            <select
              id="matiereId"
              name="matiereId"
              className="form-select"
              value={formData.matiereId}
              onChange={handleChange}
              required
            >
              <option value="">Sélectionner une matière</option>
              {matieres.map(matiere => (
                <option key={matiere.id} value={matiere.id}>
                  {matiere.nom}
                </option>
              ))}
            </select>
          </div>
        </div>

        <div className="row">
          <div className="col-md-6 mb-3">
            <label htmlFor="dateAbsence" className="form-label">Date d'absence *</label>
            <input
              type="date"
              id="dateAbsence"
              name="dateAbsence"
              className="form-control"
              value={formData.dateAbsence}
              onChange={handleChange}
              required
            />
          </div>

          <div className="col-md-6 mb-3">
            <div className="form-check mt-4">
              <input
                type="checkbox"
                id="justifiee"
                name="justifiee"
                className="form-check-input"
                checked={formData.justifiee}
                onChange={handleChange}
              />
              <label htmlFor="justifiee" className="form-check-label">
                Absence justifiée
              </label>
            </div>
          </div>
        </div>

        <div className="mb-3">
          <label htmlFor="motif" className="form-label">Motif (optionnel)</label>
          <textarea
            id="motif"
            name="motif"
            className="form-control"
            rows="3"
            value={formData.motif}
            onChange={handleChange}
            placeholder="Raison de l'absence..."
          />
        </div>

        <div className="d-grid gap-2">
          <button
            type="submit"
            className="btn btn-primary btn-lg"
            disabled={loading}
          >
            {loading ? (
              <>
                <span className="spinner-border spinner-border-sm me-2" role="status" aria-hidden="true"></span>
                Ajout en cours...
              </>
            ) : 'Ajouter l\'absence'}
          </button>
        </div>
      </form>
    </div>
  );
}

export default AbsenceForm;