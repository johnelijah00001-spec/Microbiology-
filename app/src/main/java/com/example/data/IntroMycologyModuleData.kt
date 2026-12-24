package com.example.data

object IntroMycologyModuleData {

    val learningObjectives = listOf(
        "Define mycology and fungi.",
        "Describe fungal structure and general characteristics.",
        "Classify fungi by morphology, reproductive phyla, and clinical site of infection.",
        "Identify medically important fungi and the diseases they cause.",
        "List required specimens, diagnostic lab techniques, and antifungal drugs of choice."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Concepts About Fungi (Mycology)", SlideCategory.INTRODUCTION, listOf("Presented by Mr. Vianey and Dr. Anisia.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Definitions, structure, characteristics, classification, medical fungi, specimens, lab techniques, and drugs of choice.")),
        DocumentSlideSummary(3, "Definitions: Mycology & Fungi", SlideCategory.DEFINITIONS, listOf("Mycology: branch of biology studying fungi.", "Fungi: eukaryotic organisms with chitin cell walls (nitrogen + carbohydrate); includes yeasts, molds, and mushrooms.")),
        DocumentSlideSummary(4, "Fungal Cellular Structure", SlideCategory.STRUCTURE, listOf("Eukaryotic cells containing true nuclei, nuclear membranes, ER, Golgi apparatus, mitochondria, and chitin cell walls.")),
        DocumentSlideSummary(5, "Thallus: Yeast vs Multicellular Forms", SlideCategory.STRUCTURE, listOf("Unicellular yeasts (oval, budding e.g. Candida albicans) vs multicellular filamentous hyphae (molds & mushrooms).")),
        DocumentSlideSummary(6, "Hyphae & Spore-Forming Structures", SlideCategory.STRUCTURE, listOf("Filamentous networks form a mycelium and specialized spore-bearing fruiting structures.")),
        DocumentSlideSummary(7, "General Characteristics of Fungi", SlideCategory.STRUCTURE, listOf("Non-vascular (no xylem/phloem), chitin cell wall (unlike plant cellulose), obligate or facultative aerobes.")),
        DocumentSlideSummary(8, "Nutrition & Reproduction", SlideCategory.STRUCTURE, listOf("Decompose organic matter; live saprophytically, parasitically, or mutualistically; reproduce by sexual and asexual spores.")),
        DocumentSlideSummary(9, "Fungi of Medical Importance", SlideCategory.CLASSIFICATION, listOf("Candida spp., Cryptococcus neoformans, Histoplasma capsulatum, Coccidioides spp., toxic Mushrooms, Dermatophytes.")),
        DocumentSlideSummary(10, "Candida albicans & Candidiasis", SlideCategory.DISEASES, listOf("Causes Oral thrush, Vaginal candidiasis ('cottage cheese' discharge), Cutaneous intertrigo, and Invasive candidemia.")),
        DocumentSlideSummary(11, "Oral Thrush Clinical Image", SlideCategory.CLINICAL, listOf("White curd-like oral plaques characteristic of mucosal Candida albicans infection.")),
        DocumentSlideSummary(12, "Dermatophytes (Tinea / Ringworm)", SlideCategory.DISEASES, listOf("Tinea corporis (body), T. pedis (foot), T. unguium (nails), T. capitis (scalp), T. cruris (groin), T. barbae, T. faciei.")),
        DocumentSlideSummary(13, "Tinea Clinical Photograph", SlideCategory.CLINICAL, listOf("Annular erythematous scaling dermatophyte skin lesion.")),
        DocumentSlideSummary(14, "Cryptococcus neoformans", SlideCategory.DISEASES, listOf("Causes cryptococcal meningitis (especially in HIV/AIDS), pulmonary cryptococcosis, and disseminated disease.")),
        DocumentSlideSummary(15, "Histoplasma capsulatum", SlideCategory.DISEASES, listOf("Causes acute pulmonary histoplasmosis, chronic pulmonary disease mimicking TB, and disseminated RES involvement.")),
        DocumentSlideSummary(16, "Coccidioides spp. (Valley Fever)", SlideCategory.DISEASES, listOf("Causes acute pulmonary fever/rash, chronic nodular/cavitary lung lesions, and disseminated meningitis/bone infection.")),
        DocumentSlideSummary(17, "Toxic Mushrooms (Mycetism)", SlideCategory.DISEASES, listOf("Amatoxin poisoning (e.g., Amanita spp.) produces severe gastrointestinal, hepatic, and renal damage.")),
        DocumentSlideSummary(18, "Specimens for Fungal Diagnosis", SlideCategory.DIAGNOSTICS, listOf("Skin scrapings, nail clippings, hair samples, blood, CSF, pleural fluid, sputum, HVS, urine, nasopharyngeal swabs, gastric washings.")),
        DocumentSlideSummary(19, "Laboratory Diagnostic Techniques", SlideCategory.DIAGNOSTICS, listOf("10% Potassium Hydroxide (KOH) wet prep, Culture, Fluorescent direct microscopy, Germ tube test, and India ink stain.")),
        DocumentSlideSummary(20, "Candida Fluorescence & Budding Yeast", SlideCategory.CLINICAL, listOf("Micrograph demonstrating fluorescent/budding Candida albicans cells.")),
        DocumentSlideSummary(21, "Cryptococcus India Ink Preparation", SlideCategory.CLINICAL, listOf("Clear halo capsules surrounding budding C. neoformans cells against dark India ink background.")),
        DocumentSlideSummary(22, "Antifungal Drugs of Choice", SlideCategory.TREATMENT, listOf("Clotrimazole, Miconazole, Nystatin, Fluconazole, Itraconazole, Terbinafine, Griseofulvin, Voriconazole, Posaconazole.")),
        DocumentSlideSummary(23, "Morphological Classification: Yeasts", SlideCategory.CLASSIFICATION, listOf("Unicellular oval fungi reproducing by budding or fission (Candida, Cryptococcus neoformans).")),
        DocumentSlideSummary(24, "Yeast-Like Fungi & Molds", SlideCategory.CLASSIFICATION, listOf("Yeast-like forms produce pseudohyphae; molds grow as multicellular filamentous hyphae forming a mycelium (e.g., Aspergillus).")),
        DocumentSlideSummary(25, "Septate vs Aseptate Hyphae", SlideCategory.STRUCTURE, listOf("Diagrams distinguishing cross-walled septate hyphae from continuous coenocytic aseptate hyphae.")),
        DocumentSlideSummary(26, "Dimorphic Fungi (Thermal Dimorphism)", SlideCategory.CLASSIFICATION, listOf("Grow as yeasts at body temperature (35–37 °C) and as molds in the cooler environment (25–30 °C).")),
        DocumentSlideSummary(27, "Modern Phyla Classification", SlideCategory.CLASSIFICATION, listOf("Grouped by sexual and asexual spore types: Ascomycota, Zygomycota, Basidiomycota, and Chytridiomycota.")),
        DocumentSlideSummary(28, "Phyla Spore Summary", SlideCategory.CLASSIFICATION, listOf("Ascospores/conidia (Ascomycota), zygospores/sporangiospores (Zygomycota), basidiospores (Basidiomycota), motile zoospores (Chytrids).")),
        DocumentSlideSummary(29, "Clinical Classification: Superficial & Cutaneous", SlideCategory.CLASSIFICATION, listOf("Superficial: outermost skin/hair/mucosa; Cutaneous: epidermis below stratum corneum, hair shaft, nail plate.")),
        DocumentSlideSummary(30, "Subcutaneous & Systemic Mycoses", SlideCategory.CLASSIFICATION, listOf("Subcutaneous: dermis, subcutis, muscle/fascia; Systemic: infect healthy hosts (Histoplasma, Coccidioides, Cryptococcus).")),
        DocumentSlideSummary(31, "Opportunistic Fungi", SlideCategory.CLASSIFICATION, listOf("Cause severe disease when host immunity is impaired (Candida spp., Cryptococcus spp., Histoplasma).")),
        DocumentSlideSummary(32, "Key Points", SlideCategory.ASSESSMENT, listOf("Summarizes chitin walls, KOH/India ink/germ tube diagnostics, dimorphism, and major azoles/polyenes.")),
        DocumentSlideSummary(33, "Evaluation Questions", SlideCategory.ASSESSMENT, listOf("Five questions on fungal structure, clinical classification, phyla, 5 antifungal drugs, and 3 lab specimens.")),
        DocumentSlideSummary(34, "References", SlideCategory.ASSESSMENT, listOf("Medical mycology course references.")),
        DocumentSlideSummary(35, "End of Session", SlideCategory.ASSESSMENT, listOf("Conclusion of Part 6: Introduction to Mycology."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "myc_fungi",
            module = CourseModule.INTRO_MYCOLOGY,
            term = "Mycology & Fungi",
            badge = "Eukaryotic • Chitin",
            definition = "Mycology is the study of fungi—eukaryotic, non-vascular organisms whose cell walls contain chitin (nitrogen plus carbohydrate) rather than plant cellulose.",
            detailsTitle = "Key Cellular Characteristics",
            details = listOf(
                "True nucleus with nuclear membrane, ER, Golgi, and mitochondria",
                "Obligate or facultative aerobes living saprophytically, parasitically, or mutualistically",
                "Reproduce via sexual and asexual spores"
            ),
            examples = listOf("Yeasts", "Molds", "Mushrooms", "Dimorphic fungi"),
            slideRef = 3
        ),
        KeyTerm(
            id = "myc_morphology",
            module = CourseModule.INTRO_MYCOLOGY,
            term = "Yeasts, Molds & Pseudohyphae",
            badge = "Thallus Forms",
            definition = "Yeasts are unicellular budding organisms; yeast-like fungi form elongated bud chains called pseudohyphae; molds form multicellular branching hyphae (mycelium).",
            detailsTitle = "Hyphal Architecture",
            details = listOf(
                "Septate hyphae contain cross-walls dividing compartments",
                "Aseptate (coenocytic) hyphae lack septa",
                "Thallus is the vegetative body of a fungus"
            ),
            examples = listOf("Candida albicans (yeast/pseudohyphae)", "Aspergillus (mold)"),
            slideRef = 23
        ),
        KeyTerm(
            id = "myc_dimorphic",
            module = CourseModule.INTRO_MYCOLOGY,
            term = "Thermal Dimorphism",
            badge = "37 °C vs 25 °C",
            definition = "Ability of certain pathogenic fungi to switch between a mold form at ambient temperature (25–30 °C) and a yeast form at human body temperature (35–37 °C).",
            detailsTitle = "Clinical Relevance",
            details = listOf(
                "Mold in soil produces infectious spores for inhalation",
                "Yeast phase inside warm host tissues causes systemic infection"
            ),
            examples = listOf("Histoplasma capsulatum", "Coccidioides spp."),
            slideRef = 26
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "myc_phyla",
            module = CourseModule.INTRO_MYCOLOGY,
            title = "Four Fungal Phyla by Spore Type",
            badge = "Taxonomy",
            description = "Classified by sexual and asexual reproductive spores.",
            items = listOf(
                "Ascomycota (Ascomycetes): Ascospores (sexual) & Conidia (asexual)",
                "Zygomycota (Zygomycetes): Zygospores (sexual) & Sporangiospores (asexual)",
                "Basidiomycota (Basidiomycetes): Basidiospores (sexual) & occasional conidia",
                "Chytridiomycota (Chytrids): Resting spores (sexual) & motile zoospores (asexual)"
            ),
            slideRef = 27
        ),
        LabClassificationGroup(
            id = "myc_clinical_site",
            module = CourseModule.INTRO_MYCOLOGY,
            title = "Clinical Classification by Infection Site",
            badge = "Tissue Depth",
            description = "Categories based on anatomic tissue depth and host immune status.",
            items = listOf(
                "Superficial mycoses: outermost skin, hair, and mucosa",
                "Cutaneous mycoses: deeper epidermis, hair shaft, and nail plate (Dermatophytes)",
                "Subcutaneous mycoses: dermis, subcutaneous tissue, muscle, and fascia",
                "Systemic mycoses: infect healthy hosts (Histoplasma, Coccidioides, Cryptococcus)",
                "Opportunistic mycoses: infect immunocompromised hosts (Candida, Cryptococcus, Histoplasma)"
            ),
            slideRef = 29
        ),
        LabClassificationGroup(
            id = "myc_diagnostics",
            module = CourseModule.INTRO_MYCOLOGY,
            title = "Mycology Lab Techniques & Antifungals",
            badge = "Lab & Drugs",
            description = "Core microscopy preps, cultures, and therapeutic classes.",
            items = listOf(
                "Lab methods: 10% KOH wet prep, fungal culture, fluorescent microscopy, germ tube test, India ink",
                "Drugs of choice: Clotrimazole, Miconazole, Nystatin, Fluconazole, Itraconazole, Terbinafine, Griseofulvin, Voriconazole, Posaconazole"
            ),
            slideRef = 19
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "myc_candida",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Candida albicans",
            groupLabel = "Yeast & Yeast-Like",
            stainAndMorphology = "Oval budding yeast & pseudohyphae; positive germ tube test",
            keyCharacteristics = listOf("Opportunistic commensal of mucosa", "Fluoresces and forms germ tubes in serum"),
            diseases = listOf("Oral thrush (white curd-like plaques)", "Vaginal candidiasis ('cottage cheese' discharge)", "Cutaneous intertrigo", "Invasive candidemia"),
            specimens = listOf("Oral/high vaginal swabs (HVS)", "Skin scrapings", "Blood", "Urine"),
            diagnosticTechniques = listOf("10% KOH wet prep", "Germ tube test", "Fluorescent microscopy", "Culture"),
            drugsOfChoice = listOf("Nystatin", "Clotrimazole", "Miconazole", "Fluconazole", "Voriconazole"),
            slideRef = 10
        ),
        BacterialProfile(
            id = "myc_dermatophytes",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Dermatophytes (Tinea / Ringworm)",
            groupLabel = "Cutaneous Mycoses",
            stainAndMorphology = "Keratinophilic septate filamentous hyphae on KOH prep",
            keyCharacteristics = listOf("Invade epidermis, hair shaft, and nail plate", "Named by anatomic site"),
            diseases = listOf("Tinea corporis (body)", "Tinea pedis (foot)", "Tinea unguium (nails)", "Tinea capitis (scalp)", "Tinea cruris (groin)", "Tinea barbae & Tinea faciei"),
            specimens = listOf("Skin scrapings", "Nail clippings", "Hair samples"),
            diagnosticTechniques = listOf("10% KOH wet mount", "Fungal culture"),
            drugsOfChoice = listOf("Terbinafine", "Griseofulvin", "Clotrimazole", "Miconazole", "Itraconazole"),
            slideRef = 12
        ),
        BacterialProfile(
            id = "myc_crypto",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Cryptococcus neoformans",
            groupLabel = "Encapsulated Yeast",
            stainAndMorphology = "Encapsulated budding yeast with wide clear halo on India ink",
            keyCharacteristics = listOf("Polysaccharide capsule resists phagocytosis", "Major opportunistic pathogen in HIV/AIDS"),
            diseases = listOf("Cryptococcal meningitis", "Pulmonary cryptococcosis", "Disseminated cryptococcosis"),
            specimens = listOf("CSF", "Blood", "Sputum", "Pleural fluid"),
            diagnosticTechniques = listOf("India ink preparation", "Culture", "Fluorescent microscopy"),
            drugsOfChoice = listOf("Fluconazole", "Itraconazole", "Voriconazole", "Posaconazole"),
            slideRef = 14
        ),
        BacterialProfile(
            id = "myc_histo",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Histoplasma capsulatum",
            groupLabel = "Dimorphic Systemic Fungus",
            stainAndMorphology = "Thermal dimorphic fungus (yeast at 37 °C, mold at 25 °C)",
            keyCharacteristics = listOf("Chronic pulmonary form closely mimics tuberculosis", "Spreads to liver, spleen, lymph nodes, and bone marrow"),
            diseases = listOf("Acute pulmonary histoplasmosis", "Chronic pulmonary histoplasmosis", "Disseminated histoplasmosis"),
            specimens = listOf("Sputum", "Blood", "Gastric washings", "Pleural fluid"),
            diagnosticTechniques = listOf("Fungal culture", "Direct fluorescence microscopy"),
            drugsOfChoice = listOf("Itraconazole", "Fluconazole", "Posaconazole"),
            slideRef = 15
        ),
        BacterialProfile(
            id = "myc_coccidioides",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Coccidioides spp. (Valley Fever)",
            groupLabel = "Dimorphic Systemic Fungus",
            stainAndMorphology = "Dimorphic pathogen with environmental hyphae / host spherules",
            keyCharacteristics = listOf("Can cause chronic lung nodules/cavities like TB", "Disseminates to skin, meninges, bones, and joints"),
            diseases = listOf("Coccidioidomycosis (acute/chronic pulmonary & disseminated meningitis)"),
            specimens = listOf("Sputum", "CSF", "Pleural fluid", "Blood"),
            diagnosticTechniques = listOf("10% KOH / microscopy", "Culture"),
            drugsOfChoice = listOf("Fluconazole", "Itraconazole", "Voriconazole", "Posaconazole"),
            slideRef = 16
        ),
        BacterialProfile(
            id = "myc_mushroom",
            module = CourseModule.INTRO_MYCOLOGY,
            species = "Toxic Mushrooms (e.g., Amanita spp.)",
            groupLabel = "Basidiomycota • Mycetism",
            stainAndMorphology = "Multicellular macroscopic fruiting basidiocarp",
            keyCharacteristics = listOf("Produces potent amatoxins upon ingestion"),
            diseases = listOf("Mushroom poisoning (mycetism): severe GI distress, acute liver & kidney failure"),
            specimens = listOf("Gastric washings", "Urine / blood (clinical toxicology)"),
            diagnosticTechniques = listOf("Clinical history & toxicological assessment"),
            drugsOfChoice = listOf("Urgent medical detoxification & organ support (no routine antifungal)"),
            slideRef = 17
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "myc_q1",
            module = CourseModule.INTRO_MYCOLOGY,
            number = 1,
            question = "Describe the key structural components of a fungal cell.",
            slideRef = 4,
            keyPoints = listOf(
                "Eukaryotic cell with chitin cell wall, true nucleus + nuclear membrane, ER, Golgi apparatus, and mitochondria.",
                "Vegetative thallus forms unicellular yeasts or filamentous hyphae/mycelium."
            )
        ),
        DocumentQuestion(
            id = "myc_q2",
            module = CourseModule.INTRO_MYCOLOGY,
            number = 2,
            question = "Classify medically important fungi according to the body location of infection.",
            slideRef = 29,
            keyPoints = listOf(
                "Superficial (outermost skin/hair/mucosa), Cutaneous (epidermis/hair/nails), Subcutaneous (dermis/muscle/fascia), Systemic (healthy hosts), and Opportunistic (immunocompromised hosts)."
            )
        ),
        DocumentQuestion(
            id = "myc_q3",
            module = CourseModule.INTRO_MYCOLOGY,
            number = 3,
            question = "Classify fungi into their four phyla and name the sexual/asexual spores of each.",
            slideRef = 27,
            keyPoints = listOf(
                "Ascomycota (ascospores / conidia), Zygomycota (zygospores / sporangiospores), Basidiomycota (basidiospores / conidia), and Chytridiomycota (resting spore / motile zoospores)."
            )
        ),
        DocumentQuestion(
            id = "myc_q4",
            module = CourseModule.INTRO_MYCOLOGY,
            number = 4,
            question = "List five antifungal drugs of choice mentioned in the lecture.",
            slideRef = 22,
            keyPoints = listOf(
                "Fluconazole, Itraconazole, Clotrimazole, Miconazole, Nystatin, Terbinafine, Griseofulvin, Voriconazole, and Posaconazole."
            )
        ),
        DocumentQuestion(
            id = "myc_q5",
            module = CourseModule.INTRO_MYCOLOGY,
            number = 5,
            question = "Name three laboratory specimens collected to diagnose Tinea and Candida infections.",
            slideRef = 18,
            keyPoints = listOf(
                "Skin scrapings, nail clippings, hair samples (for Tinea), and high vaginal/oral swabs or blood (for Candida)."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "myc_quiz1",
            module = CourseModule.INTRO_MYCOLOGY,
            question = "What primary structural polysaccharide forms the rigid fungal cell wall?",
            options = listOf("Cellulose", "Peptidoglycan", "Chitin", "Mycolic acid"),
            correctIndex = 2,
            explanation = "Fungal cell walls are built from chitin (composed of nitrogen and carbohydrate), distinguishing them from plants and bacteria.",
            slideRef = 3
        ),
        QuizItem(
            id = "myc_quiz2",
            module = CourseModule.INTRO_MYCOLOGY,
            question = "Which stain reveals a clear halo capsule around Cryptococcus neoformans in CSF?",
            options = listOf("Ziehl-Neelsen stain", "India ink method", "Giemsa smear", "Silver impregnation"),
            correctIndex = 1,
            explanation = "India ink outlines the polysaccharide capsule of Cryptococcus neoformans as a clear halo against a dark background.",
            slideRef = 21
        ),
        QuizItem(
            id = "myc_quiz3",
            module = CourseModule.INTRO_MYCOLOGY,
            question = "At body temperature (35–37 °C), thermally dimorphic fungi predominantly exist as:",
            options = listOf("Yeast forms", "Filamentous molds", "Aseptate mushrooms", "Zoospores"),
            correctIndex = 0,
            explanation = "Dimorphic fungi grow as yeasts at 35–37 °C inside the body and as molds at 25–30 °C in the environment.",
            slideRef = 26
        ),
        QuizItem(
            id = "myc_quiz4",
            module = CourseModule.INTRO_MYCOLOGY,
            question = "Which phyla pair matches Zygomycota with its sexual and asexual spores?",
            options = listOf("Ascospores & Conidia", "Zygospores & Sporangiospores", "Basidiospores & Conidia", "Resting spores & Zoospores"),
            correctIndex = 1,
            explanation = "Zygomycota (Zygomycetes) produce sexual zygospores and asexual sporangiospores.",
            slideRef = 27
        ),
        QuizItem(
            id = "myc_quiz5",
            module = CourseModule.INTRO_MYCOLOGY,
            question = "Which rapid wet-mount preparation clears host keratin to visualize dermatophyte hyphae?",
            options = listOf("10% Potassium Hydroxide (KOH)", "Acetic acid", "Methylene blue alone", "Saline agglutination"),
            correctIndex = 0,
            explanation = "A 10% KOH wet prep dissolves keratinized skin, nail, and hair debris while leaving chitinous fungal hyphae intact.",
            slideRef = 19
        )
    )
}
