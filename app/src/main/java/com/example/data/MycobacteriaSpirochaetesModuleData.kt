package com.example.data

object MycobacteriaSpirochaetesModuleData {

    val learningObjectives = listOf(
        "Define mycobacteria and spirochaetes bacteria.",
        "List mycobacteria and spirochaetes bacteria of medical importance.",
        "Describe general characteristics of mycobacteria and spirochaetes bacteria.",
        "Explain the diseases caused by mycobacteria and spirochaetes.",
        "Identify specimens required for laboratory diagnosis of mycobacteria and spirochaetes.",
        "Identify laboratory diagnostic techniques used for mycobacteria and spirochaetes.",
        "Mention drugs of choice used in the treatment of mycobacteria and spirochaetes."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Mycobacteria and Spirochaetes", SlideCategory.INTRODUCTION, listOf("Presented by Mr. Vianey and Dr. Anisia.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Covers definitions, medical species, characteristics, diseases, specimens, lab tests, and drugs of choice.")),
        DocumentSlideSummary(3, "Definition of Mycobacteria", SlideCategory.DEFINITIONS, listOf("Rod-shaped, obligate aerobic, non-spore-forming acid-fast bacilli (AFB).", "Includes M. tuberculae, M. leprae, M. bovis, M. kansasii, M. avium, M. lepromatosis, and M. microti.")),
        DocumentSlideSummary(4, "Definition of Spirochaetes", SlideCategory.DEFINITIONS, listOf("Thin-walled, flexible, spiral-shaped bacteria with a corkscrew appearance and axial filaments (endoflagella).", "Key genera: Treponema, Borrelia, and Leptospira.")),
        DocumentSlideSummary(5, "Spiral Morphology Overview", SlideCategory.STRUCTURE, listOf("Endoflagella enable corkscrew motility inside viscous media and tissue.")),
        DocumentSlideSummary(6, "Medically Important Species", SlideCategory.CLASSIFICATION, listOf("Mycobacteria: M. tuberculosis, M. leprae, M. africanum.", "Spirochaetes: Treponema pallidum, T. pertenue, Borrelia spp., Leptospira spp.")),
        DocumentSlideSummary(7, "Characteristics of Mycobacteria", SlideCategory.STRUCTURE, listOf("Elongated thin rods, non-motile, non-sporing, strictly aerobic, and UV-sensitive.", "Slow-growing: M. tuberculosis takes 15–20 hours per generation.")),
        DocumentSlideSummary(8, "Why Mycobacteria Fail Gram Stain", SlideCategory.DIAGNOSTICS, listOf("Thick, waxy, lipid-rich mycolic acid cell wall blocks crystal violet and safranin penetration.", "Acid-fast: resists decolorization by acid-alcohol after carbolfuchsin staining.")),
        DocumentSlideSummary(9, "Characteristics of Spirochaetes", SlideCategory.STRUCTURE, listOf("Thin, slender, helical cells with protoplasmic cylinder, lipid-rich outer membrane, and periplasmic axial fibrils.")),
        DocumentSlideSummary(10, "Spirochaete Anatomy Diagram", SlideCategory.STRUCTURE, listOf("Shows protoplasmic cylinder, axial fibrils (endoflagella), and outer membrane envelope.")),
        DocumentSlideSummary(11, "Why Spirochaetes Fail Gram Stain", SlideCategory.DIAGNOSTICS, listOf("Too thin, slender, and tightly coiled to resolve under standard light microscopy.", "Visualized via dark-field microscopy or silver impregnation staining.")),
        DocumentSlideSummary(12, "Diseases: Tuberculosis & Leprosy", SlideCategory.DISEASES, listOf("Mycobacteria cause Tuberculosis (M. tuberculosis) and Leprosy (M. leprae).")),
        DocumentSlideSummary(13, "Tuberculosis Pathogenesis", SlideCategory.DISEASES, listOf("Inhaled bacilli enter alveolar macrophages, replicate, and can seed lungs, CNS, bones, liver, spleen, and genitourinary tract.")),
        DocumentSlideSummary(14, "Leprosy (Hansen's Disease)", SlideCategory.DISEASES, listOf("Caused by M. leprae; affects skin, peripheral nerves, and upper respiratory mucosa.")),
        DocumentSlideSummary(15, "Diseases Caused by Spirochaetes", SlideCategory.DISEASES, listOf("Includes Syphilis (T. pallidum), Yaws (T. pertenue), Relapsing Fever (Borrelia), Leptospirosis, and Lyme disease.")),
        DocumentSlideSummary(16, "Syphilis, Yaws & Relapsing Fever", SlideCategory.DISEASES, listOf("Relapsing fever occurs in louse-borne and tick-borne forms.")),
        DocumentSlideSummary(17, "Specimens for Mycobacteria", SlideCategory.DIAGNOSTICS, listOf("Sputum, gastric washings, urine, pleural fluid, CSF, synovial fluid, tissue biopsy, blood, skin slit smear, and ascitic/pericardial fluid.")),
        DocumentSlideSummary(18, "Specimens for Spirochaetes", SlideCategory.DIAGNOSTICS, listOf("Serous exudate/fluid from chancre, peripheral blood, and tissue biopsy.")),
        DocumentSlideSummary(19, "Specimen Handling Notes", SlideCategory.DIAGNOSTICS, listOf("Selects specimens based on pulmonary vs extrapulmonary or systemic involvement.")),
        DocumentSlideSummary(20, "Ziehl-Neelsen & Fluorescence", SlideCategory.DIAGNOSTICS, listOf("ZN stain: hot carbolfuchsin, acid-alcohol decolorizer, methylene blue counterstain.", "Fluorescence microscopy uses auramine-rhodamine / auramine O.")),
        DocumentSlideSummary(21, "Culture, PCR & Histopathology", SlideCategory.DIAGNOSTICS, listOf("Mycobacteria diagnosed by ZN, auramine fluorescence, culture, PCR, and H&E histopathology.")),
        DocumentSlideSummary(22, "Lab Diagnosis of Spirochaetes", SlideCategory.DIAGNOSTICS, listOf("T. pallidum: RPR/VDRL, FTA-ABS, TPHA, dark-field microscopy, silver impregnation, PCR.", "Borrelia: Giemsa-stained blood smear.")),
        DocumentSlideSummary(23, "Mycobacterium Micrograph", SlideCategory.CLINICAL, listOf("Acid-fast red bacilli contrasted against a blue background on Ziehl-Neelsen stain.")),
        DocumentSlideSummary(24, "Diagnostic Summary Highlights", SlideCategory.DIAGNOSTICS, listOf("Compares direct visualization, serology, and molecular methods across both groups.")),
        DocumentSlideSummary(25, "Summary Matrix: Mycobacteria & T. pallidum", SlideCategory.TREATMENT, listOf("TB drugs: Rifampicin (R), Isoniazid (H), Ethambutol (E), Pyrazinamide (Z), Streptomycin (S).", "Leprosy drugs: Dapsone, Clofazimine, Rifampicin; Syphilis: Benzathine/Benzyl penicillin or Erythromycin.")),
        DocumentSlideSummary(26, "Summary Matrix: Borrelia Species", SlideCategory.TREATMENT, listOf("B. duttoni (tick-borne) and B. recurrentis/B. hermsii (louse-borne) diagnosed by Giemsa blood slide and treated with Penicillin, Tetracycline, or Doxycycline.")),
        DocumentSlideSummary(27, "Clinical Chancres Images", SlideCategory.CLINICAL, listOf("Clinical photographs illustrating primary syphilitic chancre lesions.")),
        DocumentSlideSummary(28, "Key Points", SlideCategory.ASSESSMENT, listOf("Recaps acid-fast mycolic cell walls, endoflagella in spirochaetes, and first-line drugs.")),
        DocumentSlideSummary(29, "Evaluation Questions", SlideCategory.ASSESSMENT, listOf("Four review questions covering definitions, Gram stain failure, specimens, and drugs of choice.")),
        DocumentSlideSummary(30, "References", SlideCategory.ASSESSMENT, listOf("Medical microbiology textbook and lecture references.")),
        DocumentSlideSummary(31, "End of Session", SlideCategory.ASSESSMENT, listOf("Conclusion of Part 4: Mycobacteria and Spirochaetes."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "ms_mycobacteria",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            term = "Mycobacteria (Acid-Fast Bacilli)",
            badge = "Acid-Fast Rods",
            definition = "Rod-shaped, obligate aerobic, non-spore-forming bacteria that resist acid-alcohol decolorization due to their mycolic acid-rich waxy cell wall.",
            detailsTitle = "Key Traits & Species",
            details = listOf(
                "Slow-growing (M. tuberculosis generation time is 15–20 hours)",
                "UV-sensitive and strictly aerobic",
                "Fail standard Gram stain because waxy cell walls block dye uptake"
            ),
            examples = listOf("M. tuberculosis", "M. leprae", "M. bovis", "M. africanum", "M. kansasii", "M. avium"),
            slideRef = 3
        ),
        KeyTerm(
            id = "ms_spirochaetes",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            term = "Spirochaetes",
            badge = "Spiral • Endoflagella",
            definition = "Thin-walled, flexible, spiral-shaped bacteria with a corkscrew appearance powered by periplasmic axial filaments (endoflagella).",
            detailsTitle = "Structural Features",
            details = listOf(
                "Protoplasmic cylinder enclosed by a lipid-rich outer membrane",
                "Axial fibrils located inside the periplasmic space",
                "Too slender to resolve by standard Gram stain"
            ),
            examples = listOf("Treponema pallidum", "Treponema pertenue", "Borrelia duttoni", "Borrelia recurrentis", "Leptospira spp."),
            slideRef = 4
        ),
        KeyTerm(
            id = "ms_ziehl_neelsen",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            term = "Ziehl-Neelsen (ZN) Stain",
            badge = "AFB Staining",
            definition = "Differential acid-fast stain using heated carbolfuchsin, acid-alcohol decolorization, and methylene blue counterstain to detect mycobacteria.",
            detailsTitle = "Staining Steps",
            details = listOf(
                "Primary stain: Carbolfuchsin with gentle heat drives dye through mycolic acid",
                "Decolorizer: Acid-alcohol (acid-fast bacilli retain red color)",
                "Counterstain: Methylene blue colors background cells blue"
            ),
            examples = listOf("Red/pink beaded rods on blue background"),
            slideRef = 20
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "ms_gram_failure",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            title = "Why Routine Gram Stain Fails",
            badge = "Cell Envelope",
            description = "Both groups require specialized microscopy instead of standard Gram staining.",
            items = listOf(
                "Mycobacteria: thick waxy mycolic-acid cell wall prevents aqueous Gram dyes from penetrating",
                "Spirochaetes: extremely thin, tightly coiled diameter cannot be resolved clearly under bright-field Gram stain",
                "Alternative visualization: Ziehl-Neelsen / Auramine O (Mycobacteria) vs Dark-field / Silver impregnation / Giemsa (Spirochaetes)"
            ),
            slideRef = 8
        ),
        LabClassificationGroup(
            id = "ms_diagnostics",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            title = "Diagnostic & Serological Assays",
            badge = "Lab Methods",
            description = "Core laboratory techniques across Mycobacteria, Treponema, and Borrelia.",
            items = listOf(
                "Mycobacteria: ZN stain, Auramine-Rhodamine fluorescence, selective culture, PCR, and H&E histology",
                "Treponema pallidum: Dark-field microscopy, silver impregnation, RPR/VDRL, TPHA, FTA-ABS, PCR",
                "Borrelia species: Giemsa-stained peripheral blood smear during febrile episodes"
            ),
            slideRef = 22
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "ms_mtb",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            species = "Mycobacterium tuberculosis",
            groupLabel = "Acid-Fast Bacilli",
            stainAndMorphology = "Acid-fast thin rod (ZN positive); non-motile, non-sporing",
            keyCharacteristics = listOf("Obligate aerobe, slow generation (15–20 hrs)", "Thick mycolic acid cell wall", "Replicates inside alveolar macrophages"),
            diseases = listOf("Pulmonary tuberculosis", "Extrapulmonary TB (CNS, bones, liver/spleen, genitourinary tract)"),
            specimens = listOf("Sputum", "Gastric washings", "Pleural/CSF/synovial/ascitic fluid", "Urine", "Tissue biopsy"),
            diagnosticTechniques = listOf("Ziehl-Neelsen stain", "Auramine O fluorescence", "Culture", "PCR"),
            drugsOfChoice = listOf("Rifampicin (R)", "Isoniazid (H)", "Ethambutol (E)", "Pyrazinamide (Z)", "Streptomycin (S)"),
            slideRef = 25
        ),
        BacterialProfile(
            id = "ms_mleprae",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            species = "Mycobacterium leprae",
            groupLabel = "Acid-Fast Bacilli",
            stainAndMorphology = "Acid-fast bacillus; obligate intracellular pathogen",
            keyCharacteristics = listOf("Targets cooler tissues (skin, peripheral nerves, upper respiratory mucosa)"),
            diseases = listOf("Leprosy (Hansen's disease)"),
            specimens = listOf("Skin slit smear", "Nasal scrapings", "Tissue biopsy"),
            diagnosticTechniques = listOf("Ziehl-Neelsen stain", "Clinical & histological exam"),
            drugsOfChoice = listOf("Dapsone", "Clofazimine", "Rifampicin"),
            slideRef = 25
        ),
        BacterialProfile(
            id = "ms_tpallidum",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            species = "Treponema pallidum",
            groupLabel = "Spirochaetes",
            stainAndMorphology = "Tightly coiled slender spirochaete with endoflagella",
            keyCharacteristics = listOf("Unseen on Gram stain", "T. pertenue is a related species causing Yaws"),
            diseases = listOf("Syphilis (primary chancre to systemic stages)", "Yaws (T. pertenue)"),
            specimens = listOf("Serous fluid from chancre", "Blood", "Biopsy"),
            diagnosticTechniques = listOf("Dark-field illumination", "Silver impregnation", "RPR / VDRL", "TPHA / FTA-ABS", "PCR"),
            drugsOfChoice = listOf("Benzathine penicillin", "Benzyl penicillin", "Erythromycin"),
            slideRef = 25
        ),
        BacterialProfile(
            id = "ms_borrelia_duttoni",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            species = "Borrelia duttoni",
            groupLabel = "Spirochaetes",
            stainAndMorphology = "Loosely coiled spirochaete visible on Giemsa smear",
            keyCharacteristics = listOf("Transmitted by soft ticks", "Causes recurring febrile bacteremia"),
            diseases = listOf("Tick-borne relapsing fever"),
            specimens = listOf("Whole blood"),
            diagnosticTechniques = listOf("Giemsa-stained blood slide"),
            drugsOfChoice = listOf("Penicillin", "Tetracycline", "Doxycycline"),
            slideRef = 26
        ),
        BacterialProfile(
            id = "ms_borrelia_recurrentis",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            species = "Borrelia recurrentis & B. hermsii",
            groupLabel = "Spirochaetes",
            stainAndMorphology = "Flexible spiral spirochaetes with periplasmic endoflagella",
            keyCharacteristics = listOf("Human body louse vector (B. recurrentis)", "Related relapsing fever agents"),
            diseases = listOf("Louse-borne relapsing fever"),
            specimens = listOf("Whole blood"),
            diagnosticTechniques = listOf("Giemsa-stained blood slides"),
            drugsOfChoice = listOf("Penicillin", "Tetracycline", "Doxycycline"),
            slideRef = 26
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "ms_q1",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            number = 1,
            question = "Why do Mycobacteria and Spirochaetes fail to stain well with the routine Gram stain?",
            slideRef = 8,
            keyPoints = listOf(
                "Mycobacteria possess a thick, waxy, mycolic-acid lipid cell wall that resists Gram dye penetration.",
                "Spirochaetes are too thin and slender to be resolved by standard bright-field Gram staining."
            )
        ),
        DocumentQuestion(
            id = "ms_q2",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            number = 2,
            question = "List laboratory specimens used to diagnose Mycobacterium tuberculosis and Treponema pallidum.",
            slideRef = 17,
            keyPoints = listOf(
                "M. tuberculosis: sputum, gastric washings, pleural/CSF/synovial/ascitic fluid, urine, blood, and biopsy.",
                "T. pallidum: serous fluid from chancre, blood, and lesion biopsy."
            )
        ),
        DocumentQuestion(
            id = "ms_q3",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            number = 3,
            question = "Outline the laboratory diagnostic techniques for Tuberculosis, Leprosy, Syphilis, and Relapsing fever.",
            slideRef = 25,
            keyPoints = listOf(
                "TB & Leprosy: Ziehl-Neelsen acid-fast stain (and auramine fluorescence / culture / PCR for TB).",
                "Syphilis: Dark-field microscopy, silver impregnation, RPR/VDRL, TPHA, and FTA-ABS.",
                "Borrelia relapsing fever: Giemsa-stained peripheral blood smear."
            )
        ),
        DocumentQuestion(
            id = "ms_q4",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            number = 4,
            question = "State the first-line drugs of choice for Tuberculosis, Leprosy, Syphilis, and Borrelia infections.",
            slideRef = 25,
            keyPoints = listOf(
                "TB: Rifampicin, Isoniazid, Ethambutol, Pyrazinamide, Streptomycin.",
                "Leprosy: Dapsone, Clofazimine, Rifampicin.",
                "Syphilis: Benzathine/Benzyl penicillin (or Erythromycin); Borrelia: Penicillin, Tetracycline, or Doxycycline."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "ms_quiz1",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            question = "Which structural feature prevents Mycobacteria from taking up routine Gram stains?",
            options = listOf("Peptidoglycan-free capsule", "Thick waxy mycolic-acid cell wall", "Periplasmic endoflagella", "Endospore coat"),
            correctIndex = 1,
            explanation = "Mycobacteria have a lipid-rich mycolic acid cell wall that blocks aqueous Gram dyes and retains carbolfuchsin in the Ziehl-Neelsen stain.",
            slideRef = 8
        ),
        QuizItem(
            id = "ms_quiz2",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            question = "Which structures allow spirochaetes to move in a corkscrew fashion?",
            options = listOf("Pili and fimbriae", "Periplasmic axial filaments (endoflagella)", "Contractile vacuoles", "Chitin fibrils"),
            correctIndex = 1,
            explanation = "Spirochaetes propel themselves using axial filaments (endoflagella) housed inside the periplasmic space.",
            slideRef = 4
        ),
        QuizItem(
            id = "ms_quiz3",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            question = "What is the specimen and stain of choice for diagnosing Borrelia duttoni relapsing fever?",
            options = listOf("Sputum with Ziehl-Neelsen", "Blood with Giemsa stain", "Chancre fluid with India ink", "CSF with Gram stain"),
            correctIndex = 1,
            explanation = "Borrelia species are diagnosed on Giemsa-stained peripheral blood smears.",
            slideRef = 26
        ),
        QuizItem(
            id = "ms_quiz4",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            question = "Which multidrug regimen is standard for Mycobacterium leprae?",
            options = listOf("Dapsone, Clofazimine, Rifampicin", "Vancomycin, Gentamicin, Ciprofloxacin", "Acyclovir and Ganciclovir", "Chloramphenicol and Metronidazole"),
            correctIndex = 0,
            explanation = "Leprosy is treated with Dapsone, Clofazimine, and Rifampicin.",
            slideRef = 25
        ),
        QuizItem(
            id = "ms_quiz5",
            module = CourseModule.MYCOBACTERIA_SPIROCHAETES,
            question = "Which diagnostic tests combine dark-field visualization and serology for Treponema pallidum?",
            options = listOf("Germ tube & 10% KOH", "RPR/VDRL, TPHA, FTA-ABS, and dark-field microscopy", "Auramine O and Lowenstein-Jensen", "Tzanck smear and ELISA"),
            correctIndex = 1,
            explanation = "Syphilis is evaluated with dark-field examination or silver impregnation alongside RPR/VDRL and treponemal tests (TPHA, FTA-ABS).",
            slideRef = 22
        )
    )
}
