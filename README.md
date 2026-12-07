# Programmierung 1 (11B1660) – Quarto-Projekt

Lehrmaterial als Quarto-Website: Folien (RevealJS), Lernskript, Praktikumsblätter und Ablaufplan, deutsch und englisch.
Durchgängiges Beispiel: die Mediathek (Medieninformatik). Aufbau analog zur Datenbanken-Vorlesung (gleiches Layout, Landingpage mit Kapitelkarten, privates und öffentliches Repo).
Dieses Gerüst enthält als Beispiel **eine Folie** (Woche 2) und **ein Praktikumsblatt** (Blatt 2) in beiden Sprachen.

## Struktur
| Pfad | Zweck |
|---|---|
| `index.qmd`, `en/index.qmd` | Startseite (Hero, Karte je Woche, Blattliste) |
| `vorlesung/_vlNN-inhalt.qmd` | Inhalt der Woche NN, einmal pflegen (englisch: `en/vorlesung/`) |
| `vorlesung/vlNN.qmd` · `skript/vlNN.qmd` | Folien (RevealJS) und Lernskript, beide binden den Inhalt ein |
| `vorlesung/downloads/code/vlNN/` | **Lauffähige Programme zu den Code-Beispielen der Folien** (Download-Link unter dem Listing) |
| `uebung/ubNN.qmd`, `uebung/daten/ubNN/` | Praktikumsblätter und Startprogramme |
| `loesungen/` | **Musterlösungen**, nur im Profil `lehre` gerendert und nur im privaten Repo |
| `plan.qmd`, `plan.csv` | Ablaufplan (14 Wochen, 11 Blätter, Wochen 2 bis 12) |
| `.github/workflows/` | `render.yml` (Pages), `examples.yml` (Beispiele starten) |
| `.devcontainer/`, `compose.yml` | Codespaces/VS Code mit Quarto und JDK 25 |
| `tools/` | `export_public.sh`, `make_pdf.py`, `test_examples.sh` |

## Benutzung
```bash
quarto preview                    # Studierenden-Sicht, Live-Vorschau
quarto render --profile lehre     # inkl. Musterlösungen -> _site-lehre/ (nie veröffentlichen)
tools/test_examples.sh            # startet jedes Download-Beispiel (--loesungen: auch die Musterlösungen)
python tools/make_pdf.py _site    # PDF-Downloads aus den Folien (pip install playwright; playwright install chromium)
tools/export_public.sh ../Programmierung1   # öffentliche Kopie ohne loesungen/
```

## Konventionen
- Java 25 (LTS), IntelliJ IDEA. Beispiele starten mit `java Datei.java` (Instanz-`main`, kein Projekt nötig).
- Quellcode englisch (Bezeichner, Kommentare), Programmausgaben deutsch.
- Zu jedem Code-Beispiel auf den Folien gibt es ein lauffähiges Programm in `vorlesung/downloads/code/`, verlinkt unter dem Listing; `tools/test_examples.sh` prüft, dass es läuft.
- KI-Assistenten sind im Praktikum nicht erlaubt; AI-assisted Programming (Claude Code) kommt als Ausblick in Woche 14.
- Moderne Konstrukte (record, sealed, Pattern Matching) werden oberflächlich behandelt, Vertiefungen stehen auf als optional gekennzeichneten Folien.

## Wichtig: Lösungen
Das Profil verhindert nur das *Rendern* der Lösungen. Liegt `loesungen/` in einem öffentlichen Repository, ist es im Quelltext und in der Git-Historie sichtbar. Deshalb: privates Repo (`Programmierung1-intern`) für die Lehre und nur die Kopie aus `tools/export_public.sh` (ohne `loesungen/`) öffentlich stellen (`Programmierung1`).

## Bekannte Grenzen
- Nur Woche 2 und Blatt 2 sind ausgearbeitet; die übrigen Karten zeigen „in Vorbereitung“.
- Kein AI-Tutor und kein PDF-/PPTX-Download der Folien in diesem Gerüst; PDFs entstehen im Workflow (`tools/make_pdf.py`).
- Das HS-Layout (`assets/`) stammt aus dem Datenbanken-Projekt; HS-Logo vor dem Veröffentlichen prüfen.
- Lizenz: CC BY 4.0 (siehe `LICENSE`), ausgenommen HS-Logo/Corporate Design und Fotos Dritter.
- `site-url` und `repo-url` in `_quarto.yml` anpassen, falls das Repository anders heißt.
