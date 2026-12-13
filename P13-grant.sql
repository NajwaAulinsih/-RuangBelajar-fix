-- Setelah membuat mobile.referensi lewat Table Editor, khusus proyek dummy kelas.
GRANT USAGE ON SCHEMA mobile TO anon, authenticated;
GRANT SELECT, INSERT, UPDATE, DELETE ON mobile.referensi TO anon, authenticated;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA mobile TO anon, authenticated;
