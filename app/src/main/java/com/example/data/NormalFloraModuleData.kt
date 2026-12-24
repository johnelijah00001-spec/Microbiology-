package com.example.data

object NormalFloraModuleData {

    val learningObjectives = listOf(
        "Define normal flora, mycology, pathogen, vector, infection, and host.",
        "Identify normal flora found in different body parts and distinguish normally sterile sites.",
        "Explain the advantages and disadvantages of normal flora.",
        "Describe the classification and general characteristics of pathogens of medical importance."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Normal Flora and Pathogens", SlideCategory.INTRODUCTION, listOf("Session 1A presented by Mr. Vianey.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Covers definitions, body-site normal flora, importance of microbiota, and classification/traits of pathogens.")),
        DocumentSlideSummary(3, "Definition: Normal Flora", SlideCategory.DEFINITIONS, listOf("Microorganisms (mostly bacteria, plus fungi and viruses) naturally living on or inside the body as commensals or mutualists; can cause disease if defenses fail or microbes relocate.")),
        DocumentSlideSummary(4, "Definitions: Pathogen, Vector, Infection & Host", SlideCategory.DEFINITIONS, listOf("Pathogen causes pathology; Vector conveys pathogens; Infection is invasion into the body; Host must be susceptible.")),
        DocumentSlideSummary(5, "Definitions: Mycology, Virology & Bacteriology", SlideCategory.DEFINITIONS, listOf("Mycology studies fungi, Virology studies viruses, and Bacteriology studies bacteria.")),
        DocumentSlideSummary(6, "Types of Normal Flora (Microbiota)", SlideCategory.CLASSIFICATION, listOf("Categorized by host relationship and anatomical location; can live permanently, temporarily, or become infective when immunocompromised.")),
        DocumentSlideSummary(7, "Classification by Host Relationship", SlideCategory.CLASSIFICATION, listOf("Resident flora (long-term stable), Transient flora (temporary, non-persistent), and Opportunistic flora (harmful when host defenses fall).")),
        DocumentSlideSummary(8, "Normal Flora Summary Table by Body Location", SlideCategory.CLASSIFICATION, listOf("Maps common microbes across Skin, Nose/Nasopharynx, Mouth, GIT, Vagina, Distal Urethra, and External Ear.")),
        DocumentSlideSummary(9, "Anatomical Overview of Colonized Body Parts", SlideCategory.CLASSIFICATION, listOf("Commensal/mutual symbionts inhabit skin, eyes, nose/pharynx/tonsils, oral cavity, urethra, lower GIT, urogenital tract, and external ear.")),
        DocumentSlideSummary(10, "Skin Normal Flora", SlideCategory.BACILLI, listOf("Staphylococcus spp. (S. epidermidis), Corynebacteria spp., Propionibacterium spp., Fungi, and Micrococcus spp.")),
        DocumentSlideSummary(11, "Eyes Normal Flora", SlideCategory.BACILLI, listOf("Staphylococcus epidermidis, Haemophilus influenzae, Corynebacteria spp., viridans Streptococcus spp., and Propionibacterium spp.")),
        DocumentSlideSummary(12, "Nose Normal Flora", SlideCategory.COCCI, listOf("S. epidermidis, viridans Streptococcus spp., Neisseria sp., Haemophilus spp., Corynebacteria, Micrococcus spp., and Cutibacterium acnes.")),
        DocumentSlideSummary(13, "Mouth and Pharynx Normal Flora", SlideCategory.COCCI, listOf("S. epidermidis, S. aureus, Streptococcus spp., Neisseria, H. influenzae, Corynebacteria, Lactobacillus, Candida albicans, E. faecalis, Actinomycetes, Spirochetes, Mycoplasmas.")),
        DocumentSlideSummary(14, "Urethra Normal Flora", SlideCategory.BACILLI, listOf("S. epidermidis, Streptococcus mitis, Enterococcus faecalis, non-pathogenic Neisseria spp., Corynebacteria, Mycoplasmas, and Cutibacterium spp.")),
        DocumentSlideSummary(15, "Lower GIT Normal Flora", SlideCategory.BACILLI, listOf("S. epidermidis, S. aureus, Clostridium spp., Lactobacillus, Klebsiella spp., S. mitis, E. faecalis, Escherichia coli, Proteus sp., and Bacteroides spp.")),
        DocumentSlideSummary(16, "Vaginal Normal Flora", SlideCategory.BACILLI, listOf("Lactobacillus spp., Streptococcus spp., Staphylococcus spp., Enterococcus faecalis, Neisseria spp., Corynebacterium, and Candida albicans.")),
        DocumentSlideSummary(17, "External Ear Normal Flora", SlideCategory.COCCI, listOf("S. epidermidis, S. aureus, Corynebacterium spp., Propionibacterium (Cutibacterium) acnes, S. mitis, S. sanguinis, and Candida spp.")),
        DocumentSlideSummary(18, "Normally Sterile Sites: Central Nervous System", SlideCategory.DIAGNOSTICS, listOf("Brain, spinal cord, and cerebrospinal fluid (CSF) harbor no normal flora.")),
        DocumentSlideSummary(19, "Normally Sterile Sites: Cardiovascular & Lower Respiratory", SlideCategory.DIAGNOSTICS, listOf("Heart, blood vessels, blood, trachea, bronchi, and alveoli (lungs) are normally sterile.")),
        DocumentSlideSummary(20, "Normally Sterile Sites: Internal Organs & Tissues", SlideCategory.DIAGNOSTICS, listOf("Liver, kidneys, pancreas, spleen, muscles, and bones are free of normal flora.")),
        DocumentSlideSummary(21, "Normally Sterile Fluids & Inner Eye", SlideCategory.DIAGNOSTICS, listOf("Kidney/bladder urine (not urethra), amniotic, synovial, peritoneal, and pleural fluids, plus aqueous humor & vitreous body.")),
        DocumentSlideSummary(22, "Normally Sterile Reproductive Organs & Clinical Meaning", SlideCategory.DIAGNOSTICS, listOf("Uterus, fallopian tubes, ovaries, and testes are sterile; microbes in CSF, blood, or lungs indicate meningitis, septicemia, or pneumonia.")),
        DocumentSlideSummary(23, "Advantages of Normal Flora I", SlideCategory.DISEASES, listOf("1. Protection against pathogens (nutrient/space competition, bacteriocins & acids)  2. Digestion of complex carbs & mineral absorption (Ca, Mg).")),
        DocumentSlideSummary(24, "Advantages of Normal Flora II", SlideCategory.DISEASES, listOf("3. Immune system development & training  4. Maintaining homeostasis (e.g., skin pH stability).")),
        DocumentSlideSummary(25, "Advantages of Normal Flora III", SlideCategory.DISEASES, listOf("5. Detoxification & drug biotransformation  6. Biosynthesis of essential vitamins (Vitamin K, biotin, and B vitamins).")),
        DocumentSlideSummary(26, "Disadvantages of Normal Flora I", SlideCategory.DISEASES, listOf("Opportunistic infections (e.g., gut E. coli causing UTI if displaced) and horizontal transfer of antibiotic resistance genes.")),
        DocumentSlideSummary(27, "Disadvantages of Normal Flora II", SlideCategory.DISEASES, listOf("Production of harmful gut metabolites such as ammonia or hydrogen sulfide if unregulated.")),
        DocumentSlideSummary(28, "Disadvantages of Normal Flora III", SlideCategory.DISEASES, listOf("Interference with medical treatments and contamination of diagnostic specimens causing false test results.")),
        DocumentSlideSummary(29, "Pathogens: Concept & Division", SlideCategory.DEFINITIONS, listOf("Disease-causing agents ('germs') that invade, multiply, and trigger immune responses; divided into parasitological and microbiological pathogens.")),
        DocumentSlideSummary(30, "Classification of Pathogens", SlideCategory.CLASSIFICATION, listOf("Bacteria (E. coli, Streptococcus), Viruses (Influenza, HIV, COVID-19), Fungi (Candida, Aspergillus), Protozoa (Giardia, Plasmodium), Helminths (tapeworms, roundworms).")),
        DocumentSlideSummary(31, "Characteristics of Pathogens I", SlideCategory.STRUCTURE, listOf("Ability to infect via portals of entry (skin, respiratory, digestive), pathogenicity (tissue damage), and adherence via pili, fimbriae, or surface proteins.")),
        DocumentSlideSummary(32, "Characteristics of Pathogens II", SlideCategory.STRUCTURE, listOf("Degree of virulence (severity of harm) and diverse modes of transmission (direct contact, airborne, food/water, vectors like mosquitoes).")),
        DocumentSlideSummary(33, "Characteristics of Pathogens III", SlideCategory.STRUCTURE, listOf("Evasion of host defenses, toxin production (e.g., botulinum toxin, cholera toxin), and environmental survival outside the host.")),
        DocumentSlideSummary(34, "Characteristics of Pathogens IV", SlideCategory.STRUCTURE, listOf("Adaptability and mutation (especially viruses) enabling drug/vaccine resistance and adaptation to new hosts.")),
        DocumentSlideSummary(35, "Review Questions", SlideCategory.ASSESSMENT, listOf("Four assessment questions on pathogen, normal flora, importance of normal flora, and types of microbiological pathogens."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "nf_normal_flora",
            module = CourseModule.NORMAL_FLORA,
            term = "Normal Flora (Microbiota)",
            badge = "Commensal / Mutualist",
            definition = "Microorganisms (mostly bacteria, plus fungi and viruses) that naturally live on or inside the human body without causing disease.",
            detailsTitle = "Three Ecological Categories",
            details = listOf(
                "Resident flora: long-term, stable microbes consistently inhabiting specific sites",
                "Transient flora: temporary microbes colonizing briefly without persisting",
                "Opportunistic flora: harmless unless immunity drops or microbe enters an abnormal/sterile site"
            ),
            examples = listOf("S. epidermidis", "Lactobacillus spp.", "E. coli", "Candida albicans"),
            slideRef = 3
        ),
        KeyTerm(
            id = "nf_core_defs",
            module = CourseModule.NORMAL_FLORA,
            term = "Pathogen, Vector, Infection & Host",
            badge = "Host-Microbe Terms",
            definition = "Pathogen is an organism causing pathology; Vector transmits pathogens between hosts; Infection is pathogen invasion; Host is the susceptible organism affected.",
            detailsTitle = "Microbiology Sub-disciplines",
            details = listOf(
                "Mycology: branch of microbiology studying fungi",
                "Virology: branch of microbiology studying viruses",
                "Bacteriology: branch of microbiology studying bacteria"
            ),
            examples = listOf("Pathogen", "Vector", "Infection", "Susceptible Host"),
            slideRef = 4
        ),
        KeyTerm(
            id = "nf_sterile_sites",
            module = CourseModule.NORMAL_FLORA,
            term = "Normally Sterile Body Compartments",
            badge = "Diagnostic Rule",
            definition = "Internal organs, CSF, blood, lower respiratory tract (trachea, bronchi, alveoli), bladder urine, internal eye, and reproductive gonads/uterus normally lack flora.",
            detailsTitle = "Significance of Finding Microbes",
            details = listOf(
                "Microbes in CSF indicate meningitis",
                "Microbes in blood indicate septicemia",
                "Microbes in alveoli/lungs indicate pneumonia"
            ),
            examples = listOf("CSF", "Blood", "Alveoli", "Bladder Urine", "Internal Organs"),
            slideRef = 18
        ),
        KeyTerm(
            id = "nf_pathogen_traits",
            module = CourseModule.NORMAL_FLORA,
            term = "Pathogenicity, Adherence & Virulence",
            badge = "Virulence Traits",
            definition = "Pathogens enter through suitable portals, attach via pili/fimbriae, evade immunity, produce toxins (botulinum, cholera), survive harsh environments, and mutate.",
            detailsTitle = "Divisions of Pathogens",
            details = listOf(
                "Microbiological pathogens: Bacteria, Viruses, Fungi",
                "Parasitological pathogens: Protozoa (Giardia, Plasmodium) and Helminths (tapeworms, roundworms)"
            ),
            slideRef = 31
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "nf_body_sites",
            module = CourseModule.NORMAL_FLORA,
            title = "Normal Flora by Body Site",
            badge = "8 Regions",
            description = "Characteristic resident microorganisms adapted to specific human anatomical niches.",
            items = listOf(
                "Skin & External Ear: S. epidermidis, Corynebacterium spp., Propionibacterium (Cutibacterium) acnes, Micrococcus",
                "Eyes & Nose: S. epidermidis, H. influenzae, viridans Streptococci, non-pathogenic Neisseria, Corynebacteria",
                "Mouth & Pharynx: S. epidermidis, S. aureus, Streptococcus, Lactobacillus, C. albicans, Actinomycetes, Spirochetes",
                "Lower GIT: E. coli, Bacteroides spp., Clostridium spp., Enterococcus faecalis, Klebsiella, Proteus, Lactobacillus",
                "Vagina & Distal Urethra: Lactobacillus spp., Candida albicans, Streptococcus mitis, E. faecalis, S. epidermidis"
            ),
            slideRef = 8
        ),
        LabClassificationGroup(
            id = "nf_pros_cons",
            module = CourseModule.NORMAL_FLORA,
            title = "Advantages vs Disadvantages of Normal Flora",
            badge = "Clinical Balance",
            description = "Protective physiological benefits versus clinical risks when displaced or imbalanced.",
            items = listOf(
                "Benefits: Competes with pathogens & makes bacteriocins/acids; digests complex carbs & boosts Ca/Mg uptake",
                "Benefits: Trains immunity, maintains skin pH, metabolizes drugs/toxins, synthesizes Vitamin K, biotin & B vitamins",
                "Risks: Opportunistic infections (e.g., gut E. coli causing UTI) & antibiotic resistance gene transfer",
                "Risks: Toxic metabolites (ammonia, H2S) & diagnostic specimen contamination causing false results"
            ),
            slideRef = 23
        ),
        LabClassificationGroup(
            id = "nf_pathogen_classes",
            module = CourseModule.NORMAL_FLORA,
            title = "5 Classes of Human Pathogens",
            badge = "Micro + Parasito",
            description = "Taxonomic grouping of microbiological and parasitological disease agents.",
            items = listOf(
                "Bacteria (single-celled, rapid division): E. coli, Streptococcus",
                "Viruses (obligate intracellular agents): Influenza, HIV, COVID-19",
                "Fungi (yeasts & molds): Candida, Aspergillus",
                "Protozoa (single-celled eukaryotes): Giardia, Plasmodium (malaria)",
                "Helminths (parasitic worms): Tapeworms, roundworms"
            ),
            slideRef = 30
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "nf_staph_epi",
            module = CourseModule.NORMAL_FLORA,
            species = "Staphylococcus epidermidis",
            groupLabel = "Ubiquitous Resident Flora",
            stainAndMorphology = "Gram-positive cocci colonizing skin, eyes, nose, mouth, urethra, GIT, and ear",
            keyCharacteristics = listOf("Classic resident skin commensal", "Protects mucosal/skin barriers", "Can contaminate blood cultures"),
            diseases = listOf("Opportunistic infections when skin/defense barriers are breached"),
            specimens = listOf("Skin/mucosal swabs", "Blood culture (rule out contamination)"),
            diagnosticTechniques = listOf("Culture & Gram stain differentiation from S. aureus"),
            drugsOfChoice = listOf("Targeted therapy only if true invasive opportunistic infection"),
            slideRef = 10
        ),
        BacterialProfile(
            id = "nf_ecoli_git",
            module = CourseModule.NORMAL_FLORA,
            species = "Escherichia coli (Commensal vs Displaced)",
            groupLabel = "Lower GIT Flora • Opportunistic",
            stainAndMorphology = "Gram-negative rod residing normally in the lower gastrointestinal tract",
            keyCharacteristics = listOf("Aids digestion & vitamin synthesis in gut", "Causes UTI when displaced to urinary tract"),
            diseases = listOf("Opportunistic Urinary Tract Infection (UTI) when relocated from gut"),
            specimens = listOf("Clean-catch bladder urine", "Stool"),
            diagnosticTechniques = listOf("Urine culture (distinguish urethral flora vs bladder infection)"),
            drugsOfChoice = listOf("Targeted UTI antibiotics guided by susceptibility"),
            slideRef = 26
        ),
        BacterialProfile(
            id = "nf_lactobacillus",
            module = CourseModule.NORMAL_FLORA,
            species = "Lactobacillus species",
            groupLabel = "Protective Acid-Producing Flora",
            stainAndMorphology = "Commensal rods prominent in mouth, lower GIT, and vagina",
            keyCharacteristics = listOf("Produces acids inhibiting pathogen overgrowth", "Maintains protective acidic pH"),
            diseases = listOf("Protective mutualist; loss promotes opportunistic Candida overgrowth"),
            specimens = listOf("Vaginal swab", "Oral/GIT flora studies"),
            diagnosticTechniques = listOf("Microscopy & flora balance evaluation"),
            drugsOfChoice = listOf("Preserved by avoiding unnecessary broad-spectrum antibiotics"),
            slideRef = 16
        ),
        BacterialProfile(
            id = "nf_candida_flora",
            module = CourseModule.NORMAL_FLORA,
            species = "Candida albicans",
            groupLabel = "Fungal Commensal & Opportunist",
            stainAndMorphology = "Commensal yeast found in mouth/pharynx, vagina, and external ear",
            keyCharacteristics = listOf("Normally harmless member of mucosal microbiota", "Overgrows when immunity or bacterial flora is disrupted"),
            diseases = listOf("Opportunistic mucosal or systemic candidiasis when host defenses fall"),
            specimens = listOf("Mucosal swabs"),
            diagnosticTechniques = listOf("Microscopy & fungal culture"),
            drugsOfChoice = listOf("Antifungal therapy when symptomatic"),
            slideRef = 13
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "nf_q1",
            module = CourseModule.NORMAL_FLORA,
            number = 1,
            question = "What is a pathogen?",
            slideRef = 35,
            keyPoints = listOf(
                "An organism (commonly called a germ) capable of invading a susceptible host, multiplying, and causing pathological conditions or disease."
            )
        ),
        DocumentQuestion(
            id = "nf_q2",
            module = CourseModule.NORMAL_FLORA,
            number = 2,
            question = "What is a normal flora?",
            slideRef = 35,
            keyPoints = listOf(
                "Microorganisms (mostly bacteria, as well as fungi and viruses) that naturally live on or inside the human body as commensals or mutualists without causing disease under normal host defenses."
            )
        ),
        DocumentQuestion(
            id = "nf_q3",
            module = CourseModule.NORMAL_FLORA,
            number = 3,
            question = "What are the importances of normal flora?",
            slideRef = 35,
            keyPoints = listOf(
                "1. Protection against pathogens (competition & bacteriocins/acids)  2. Aid in digestion & Ca/Mg absorption.",
                "3. Immune system development & training  4. Maintaining homeostasis (e.g., skin pH).",
                "5. Drug/toxin biotransformation  6. Synthesis of Vitamin K, biotin, and B vitamins."
            )
        ),
        DocumentQuestion(
            id = "nf_q4",
            module = CourseModule.NORMAL_FLORA,
            number = 4,
            question = "List types of microbiological pathogens?",
            slideRef = 35,
            keyPoints = listOf(
                "Microbiological pathogens include Bacteria (e.g., E. coli, Streptococcus), Viruses (e.g., Influenza, HIV, COVID-19), and Fungi (e.g., Candida, Aspergillus).",
                "(Alongside parasitological pathogens: Protozoa such as Giardia/Plasmodium and Helminths such as tapeworms/roundworms.)"
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "nf_quiz1",
            module = CourseModule.NORMAL_FLORA,
            question = "Which body fluid or site is normally colonized by resident flora rather than being sterile?",
            options = listOf(
                "Cerebrospinal fluid (CSF)",
                "Distal urethra",
                "Alveoli of the lungs",
                "Synovial joint fluid"
            ),
            correctIndex = 1,
            explanation = "The distal urethra harbors normal flora (such as S. epidermidis and E. faecalis), whereas CSF, lung alveoli, bladder urine, blood, and synovial fluid are normally sterile.",
            slideRef = 14
        ),
        QuizItem(
            id = "nf_quiz2",
            module = CourseModule.NORMAL_FLORA,
            question = "Which essential vitamins are synthesized by normal gut bacteria from simple nutrients?",
            options = listOf(
                "Vitamin A and Vitamin D",
                "Vitamin K, biotin, and B vitamins",
                "Vitamin C and Vitamin E",
                "Retinol and calciferol"
            ),
            correctIndex = 1,
            explanation = "Slide 25 highlights biosynthetic production of Vitamin K, biotin, and B vitamins by gut normal flora.",
            slideRef = 25
        ),
        QuizItem(
            id = "nf_quiz3",
            module = CourseModule.NORMAL_FLORA,
            question = "How does gut Escherichia coli typically cause a urinary tract infection (UTI)?",
            options = listOf(
                "Through mosquito vector bites",
                "By displacement from its normal gut niche into the urinary tract",
                "By forming endospores in the lungs",
                "Through viral reverse transcription"
            ),
            correctIndex = 1,
            explanation = "Normal flora becomes opportunistic when host defenses weaken or when displaced to an abnormal site—such as gut E. coli entering the urinary tract.",
            slideRef = 26
        ),
        QuizItem(
            id = "nf_quiz4",
            module = CourseModule.NORMAL_FLORA,
            question = "Finding microorganisms in the blood or CSF of a patient typically indicates:",
            options = listOf(
                "Healthy resident commensalism",
                "Transient skin colonization",
                "Infection or disease (septicemia or meningitis)",
                "Normal vitamin biosynthesis"
            ),
            correctIndex = 2,
            explanation = "Because blood, CSF, and alveoli are normally sterile, detecting microbes there indicates septicemia, meningitis, or pneumonia.",
            slideRef = 22
        ),
        QuizItem(
            id = "nf_quiz5",
            module = CourseModule.NORMAL_FLORA,
            question = "Which structures do pathogens commonly use to adhere to host cells and colonize tissues?",
            options = listOf(
                "Pili, fimbriae, or surface proteins",
                "Chitin and ergosterol",
                "Bacteriocins and bile salts",
                "Ammonia and hydrogen sulfide"
            ),
            correctIndex = 0,
            explanation = "Pathogens possess adherence mechanisms such as pili, fimbriae, or surface proteins to attach to host tissues for colonization.",
            slideRef = 31
        )
    )
}
