from pathlib import Path

from pptx import Presentation
from pptx.util import Inches, Pt
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer


ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "deliverables"
OUT.mkdir(exist_ok=True)


def add_title_slide(prs, title, subtitle):
    slide = prs.slides.add_slide(prs.slide_layouts[0])
    slide.shapes.title.text = title
    slide.placeholders[1].text = subtitle


def add_bullets_slide(prs, title, bullets):
    slide = prs.slides.add_slide(prs.slide_layouts[1])
    slide.shapes.title.text = title
    body = slide.placeholders[1].text_frame
    body.clear()
    for i, text in enumerate(bullets):
        p = body.paragraphs[0] if i == 0 else body.add_paragraph()
        p.text = text
        p.level = 0


def add_digram_slide(prs, title, left_title, left_items, right_title, right_items):
    slide = prs.slides.add_slide(prs.slide_layouts[5])
    slide.shapes.title.text = title
    for x, heading, items in ((0.8, left_title, left_items),
                              (7.0, right_title, right_items)):
        box = slide.shapes.add_textbox(Inches(x), Inches(1.5), Inches(5.5), Inches(4.8))
        tf = box.text_frame
        tf.text = heading
        tf.paragraphs[0].font.size = Pt(22)
        tf.paragraphs[0].font.bold = True
        for item in items:
            p = tf.add_paragraph()
            p.text = item
            p.level = 0
            p.font.size = Pt(18)


prs = Presentation()
prs.slide_width = Inches(13.333)
prs.slide_height = Inches(7.5)

add_title_slide(
    prs,
    "Mentor Match",
    "Gruppmedlemmar:\nArezo Hazara Jafari \nAya Turkmani \nGiovanni Fiorillo\nJAVA26 - Projektarbete",
)

add_bullets_slide(prs, "Idé", [
    "Mobilapplikationskoncept som kopplar jobsökande till erfarna mentorer.",
    "Inriktad på förberedelse, färdigheter och trygg karriärovergang.",
    "Inte en jobbtavla eller rekryteringsplattform.",
])

add_bullets_slide(prs, "Produktmål", [
    "Hitta relevanta mentorer utifrån önskad jobbtitel.",
    "Ge användaren insikt i kompetenser och karriärmöjligheter.",
    "Göra sökningen effektiv med filtrering på titel och kompetens.",
    "Visa en tydlig, utbyggbar och körbar Java-prototyp.",
])

add_bullets_slide(prs, "Målgrupp och användarbehov", [
    "Studenter som förbereder sig för arbetslivet.",
    "Arbetslösa som vill hitta en tydlig karriärväg.",
    "Yrkesverksamma som vill byta karriär.",
    "Behov: tydlig matchning, relevant vägledning och enkel filtrering.",
])

add_bullets_slide(prs, "Begränsningar", [
    "Prototypen är konsolbaserad.",
    "Mentordata lagras i minnet.",
    "Ingen extern databastjänst eller autentisering.",
    "Matchningen är regelbaserad, inte AI-baserad.",
])

add_bullets_slide(prs, "Kraven i korthet", [
    "F1-F3: registrering, användartyper och mentorlista.",
    "F4-F6: matchning och filtrering.",
    "F7-F8: mentorinformation och tydlig tomt-resultatmeddelande.",
    "N1-N4: körbarhet, robusthet, kodstruktur och svarstid.",
    "12 krav i README.md, med Hög/Medel/Låg-prioritet.",
])

add_digram_slide(
    prs,
    "Användningsfallsdiagram",
    "Aktörer",
    ["Student", "Arbetssokande", "Karriarbytare"],
    "Viktigaste användningsfall",
    ["Registrera mål", "Visa matchade mentorer", "Filtrera på titel",
     "Filtrera på kompetens", "Visa mentorprofil"],
)

add_digram_slide(
    prs,
    "Klassdiagram",
    "Model",
    ["<<abstract>> User", "Student, JobSeeker, CareerChanger",
     "Mentor", "MentorRepository / InMemoryMentorRepository"],
    "Logik",
    ["UserFactory", "MentorFactory",
     "<<interface>> MatchingStrategy", "JobAndSkillMatchingStrategy",
     "MentorMatcher", "MentorMatchFacade", "MentorMatchApp"],
)

add_bullets_slide(prs, "Designmönster", [
    "Factory-mönster: UserFactory och MentorFactory skapar objekt centralt.",
    "Strategy-mönster: MatchingStrategy möjliggör utbytbara matchningsalgoritmer.",
    "Repository-mönster: MentorRepository separerar lagring från affärslogik.",
    "Facade-mönster: MentorMatchFacade ger konsolappen ett enkelt, tydligt API.",
    "Relevans: enklare testning, utbyggbarhet och tydligt ansvar.",
])

add_bullets_slide(prs, "Produktdemonstration", [
    "1. Starta Main.",
    "2. Ange namn, användartyp och måljobb.",
    "3. Visa matchade mentorer.",
    "4. Filtrera på jobbtitel eller kompetens.",
    "5. Kör TestMentorMatch som grundläggande verifiering.",
])

add_bullets_slide(prs, "GitHub och inlämning", [
    "Källkod: https://github.com/ArezoHJ/mentormatch.git",
    "Klass- och användningsfallsdiagram: docs/",
    "Kravspecifikation: README.md",
    "Demo: kör java -cp out Main",
])

pptx_path = OUT / "MentorMatch-Projektpresentation.pptx"
prs.save(pptx_path)


styles = getSampleStyleSheet()
story = [
    Paragraph("MentorMatch - projektpresentation", styles["Title"]),
    Spacer(1, 12),
]
for slide in prs.slides:
    title = slide.shapes.title.text if slide.shapes.title else ""
    story.append(Paragraph(title, styles["Heading2"]))
    for shape in slide.shapes:
        if getattr(shape, "has_text_frame", False):
            text = "\n".join(
                p.text for p in shape.text_frame.paragraphs if p.text
            )
            if text and text != title:
                for line in text.splitlines():
                    story.append(Paragraph(line, styles["Normal"]))
    story.append(Spacer(1, 12))

pdf_path = OUT / "JAVA26-Projektarbete-GruppXX.pdf"
SimpleDocTemplate(str(pdf_path), pagesize=A4).build(story)


reflection = [
    Paragraph("Individuell reflekterande uppgift - MentorMatch", styles["Title"]),
    Spacer(1, 20),
    Paragraph("Namn: [Fyll i ditt namn]", styles["Heading2"]),
    Spacer(1, 12),
    Paragraph("1. Ditt eget bidrag", styles["Heading2"]),
    Paragraph("Beskriv din roll i gruppen.", styles["Normal"]),
    Paragraph("Vilka delar ansvarade du for och hur genomforade du dem?", styles["Normal"]),
    Spacer(1, 12),
    Paragraph("2. Ditt eget lärande", styles["Heading2"]),
    Paragraph("Vad har du lärt dig om programmering och Java?", styles["Normal"]),
    Paragraph("Vad har du lärt dig om samarbete i grupp?", styles["Normal"]),
    Paragraph("Vad hade du gjort annorlunda nästa gång?", styles["Normal"]),
]

reflection_path = OUT / "JAVA26-Projektarbete-Namn.pdf"
SimpleDocTemplate(str(reflection_path), pagesize=A4).build(reflection)

print(pptx_path)
print(pdf_path)
print(reflection_path)
