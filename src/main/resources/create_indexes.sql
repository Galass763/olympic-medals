-- Index sur les clés étrangères
CREATE INDEX idx_athlete_pays ON athlete(pays_id);
CREATE INDEX idx_medaille_athlete ON medaille(athlete_id);
CREATE INDEX idx_medaille_competition ON medaille(competition_id);
CREATE INDEX idx_medaille_pays ON medaille(pays_id);

-- Index pour les recherches fréquentes
CREATE INDEX idx_athlete_discipline ON athlete(discipline);
CREATE INDEX idx_competition_discipline ON competition(discipline);
CREATE INDEX idx_competition_statut ON competition(statut);

-- Index pour le classement (groupe par pays)
CREATE INDEX idx_medaille_type ON medaille(type);