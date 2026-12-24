package com.example.data

object GramNegativeModuleData {

    val learningObjectives: List<String> = listOf(
        "Define gram negative bacteria",
        "List gram-negative bacteria of medical importance",
        "Describe morphological appearances of gram-negative bacteria",
        "Mention diseases caused by gram-negative bacteria",
        "List laboratory specimens and drug of choice for gram-negative bacteria",
        "Describe diagnostic identification techniques of gram-negative bacteria"
    )

    val keyTerms: List<KeyTerm> = listOf(
        KeyTerm(
            id = "gn_definition",
            module = CourseModule.GRAM_NEGATIVE,
            term = "Gram Negative Bacteria",
            badge = "Staining Definition",
            definition = "Bacteria which appear red after losing the primary stain and adapting the colour of a counter stain when stained by Gram stain reagents.",
            detailsTitle = "Counter Stains Used",
            details = listOf(
                "Dilute carbolfuchsin",
                "Safranin",
                "Neutral red"
            ),
            examples = listOf("Neisseria spp.", "E. coli", "Salmonella spp.", "Vibrio cholerae"),
            slideRef = 3
        ),
        KeyTerm(
            id = "gn_cocci_traits",
            module = CourseModule.GRAM_NEGATIVE,
            term = "Gram-Negative Cocci",
            badge = "Morphology & Physiology",
            definition = "Bean-shaped diplococci; pathogenic strains are intracellular with pili, oxidase-positive and catalase-positive.",
            detailsTitle = "Diagnostic Features",
            details = listOf(
                "Non-motile and non-sporing",
                "Fastidious (require enriched media)",
                "Facultative anaerobes",
                "Include N. gonorrhoeae (human cell only host) and N. meningitidis (polysaccharide capsule)"
            ),
            examples = listOf("Neisseria gonorrhoeae", "Neisseria meningitidis"),
            slideRef = 5
        ),
        KeyTerm(
            id = "gn_bipolar_staining",
            module = CourseModule.GRAM_NEGATIVE,
            term = "Bipolar Staining (Safety Pin)",
            badge = "Characteristic Morphology",
            definition = "Short pleomorphic Gram-negative rods staining more intensely at both ends, producing a 'safety pin' appearance.",
            detailsTitle = "Key Identification Facts",
            details = listOf(
                "Seen clearly in Yersinia pestis (especially with Giemsa stain)",
                "Catalase positive, oxidase negative, non-motile",
                "Optimal growth temperature at 30°C"
            ),
            examples = listOf("Yersinia pestis", "Y. pseudotuberculosis", "Y. enterocolitica"),
            slideRef = 24
        )
    )

    val classificationGroups: List<LabClassificationGroup> = listOf(
        LabClassificationGroup(
            id = "gn_gi_tract",
            module = CourseModule.GRAM_NEGATIVE,
            title = "GI Tract (Enterobacteriaceae & Enteric Rods)",
            badge = "Slide 8",
            description = "Gram-negative bacilli primarily affecting the gastrointestinal tract.",
            items = listOf(
                "Escherichia coli",
                "Salmonella species",
                "Shigella species",
                "Vibrio species",
                "Yersinia enterocolitica"
            ),
            slideRef = 8
        ),
        LabClassificationGroup(
            id = "gn_respiratory",
            module = CourseModule.GRAM_NEGATIVE,
            title = "Respiratory Tract Pathogens",
            badge = "Slide 9",
            description = "Bacteria associated with upper and lower respiratory tract infections.",
            items = listOf(
                "Haemophilus influenzae",
                "Pseudomonas aeruginosa",
                "Klebsiella pneumoniae",
                "Bordetella species",
                "Also listed in slide: M. tuberculosis, S. pneumoniae, S. aureus"
            ),
            slideRef = 9
        ),
        LabClassificationGroup(
            id = "gn_reticuloendothelial",
            module = CourseModule.GRAM_NEGATIVE,
            title = "Reticuloendothelial Organs",
            badge = "Slide 10",
            description = "Pathogens targeting liver, spleen, lymph nodes, bone marrow, and lungs.",
            items = listOf(
                "Brucella species",
                "Yersinia species",
                "Escherichia coli",
                "Mycobacterium bovis"
            ),
            slideRef = 10
        ),
        LabClassificationGroup(
            id = "gn_zoonotic",
            module = CourseModule.GRAM_NEGATIVE,
            title = "Animal Source (Zoonotic)",
            badge = "Slide 11",
            description = "Pathogens acquired from animal reservoirs.",
            items = listOf(
                "Brucella species",
                "Yersinia species",
                "Mycobacterium bovis",
                "Borrelia burgdorferi"
            ),
            slideRef = 11
        )
    )

    val bacterialProfiles: List<BacterialProfile> = listOf(
        BacterialProfile(
            id = "n_gonorrhoeae",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Neisseria gonorrhoeae",
            groupLabel = "Gram-Negative Diplococci",
            stainAndMorphology = "Bean-shaped intracellular Gram-negative diplococci (gonococci)",
            keyCharacteristics = listOf("Oxidase+", "Catalase+", "Have pili", "Fastidious", "Human cell is the only host"),
            diseases = listOf("Gonorrhea", "Conjunctivitis in infants (conjunctivitis neonatorum)", "Pelvic inflammatory disease (PID)", "Upper respiratory tract infections"),
            specimens = listOf("High vaginal swab (HVS)", "Blood", "Urethral discharge", "Eye swab"),
            diagnosticTechniques = listOf("Culture", "Gram staining"),
            drugsOfChoice = listOf("Ceftriaxone", "Doxycycline", "Ciprofloxacin", "Azithromycin", "Erythromycin"),
            slideRef = 6
        ),
        BacterialProfile(
            id = "n_meningitidis",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Neisseria meningitidis",
            groupLabel = "Gram-Negative Diplococci",
            stainAndMorphology = "Bean-shaped intracellular Gram-negative diplococci with large polysaccharide capsule",
            keyCharacteristics = listOf("Oxidase+", "Catalase+", "Polysaccharide capsule", "Fastidious", "Non-motile"),
            diseases = listOf("Meningitis", "Meningococcemia"),
            specimens = listOf("Cerebrospinal fluid (CSF)", "Blood"),
            diagnosticTechniques = listOf("Gram staining", "Culture"),
            drugsOfChoice = listOf("Ampicillin", "Ceftriaxone", "Benzylpenicillin"),
            slideRef = 6
        ),
        BacterialProfile(
            id = "v_cholerae",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Vibrio cholerae",
            groupLabel = "Curved Gram-Negative Bacilli",
            stainAndMorphology = "Curved, comma-shaped Gram-negative rod",
            keyCharacteristics = listOf("Oxidase positive", "Motile", "Alkaline-tolerant (pH 7.4–9.6)", "Facultative anaerobe"),
            diseases = listOf("Cholera"),
            specimens = listOf("Rectal swab", "Stool", "Vomitus", "Food sample"),
            diagnosticTechniques = listOf("Culture", "Serology"),
            drugsOfChoice = listOf("Tetracycline", "Erythromycin", "Doxycycline"),
            slideRef = 13
        ),
        BacterialProfile(
            id = "e_coli",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Escherichia coli",
            groupLabel = "Enterobacteriaceae (GI Rods)",
            stainAndMorphology = "Gram-negative rods occurring singly or in pairs, with or without capsule",
            keyCharacteristics = listOf("Motile", "Facultative anaerobe", "Grows at 44°C", "Lactose fermenter", "Non-spore forming"),
            diseases = listOf("Urinary tract infection (UTI)", "Sepsis", "Neonatal meningitis", "Diarrhoea"),
            specimens = listOf("CSF", "Blood", "Urine", "Stool"),
            diagnosticTechniques = listOf("Gram stain", "Culture"),
            drugsOfChoice = listOf("Cotrimoxazole", "Nitrofurantoin", "Amoxicillin", "Gentamicin"),
            slideRef = 16
        ),
        BacterialProfile(
            id = "shigella_spp",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Shigella spp. (S. boydii, S. dysenteriae, S. flexneri, S. sonnei)",
            groupLabel = "Enterobacteriaceae (GI Rods)",
            stainAndMorphology = "Gram-negative rods arranged singly; some strains possess fimbriae",
            keyCharacteristics = listOf("Non-motile", "Non-spore forming", "Aerobic and anaerobic respiration"),
            diseases = listOf("Shigellosis (bacillary dysentery)"),
            specimens = listOf("Stool", "Rectal swab"),
            diagnosticTechniques = listOf("Gram stain", "Culture"),
            drugsOfChoice = listOf("Co-trimoxazole", "Nalidixic acid", "Ciprofloxacin"),
            slideRef = 19
        ),
        BacterialProfile(
            id = "s_typhi",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Salmonella typhi",
            groupLabel = "Enterobacteriaceae (GI Rods)",
            stainAndMorphology = "Short, straight Gram-negative bacilli (singly, no chains)",
            keyCharacteristics = listOf("Motile", "Non-spore former", "Some produce H₂S", "Non-lactose fermenter"),
            diseases = listOf("Typhoid fever", "Meningitis", "Diarrhea", "Osteomyelitis"),
            specimens = listOf("Stool", "Blood", "Urine", "CSF", "Synovial fluid"),
            diagnosticTechniques = listOf("Gram stain", "Culture", "Serology (Widal test)"),
            drugsOfChoice = listOf("Chloramphenicol", "Co-trimoxazole", "Ciprofloxacin"),
            slideRef = 21
        ),
        BacterialProfile(
            id = "s_paratyphi",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Salmonella paratyphi",
            groupLabel = "Enterobacteriaceae (GI Rods)",
            stainAndMorphology = "Short straight Gram-negative rods, capsulated",
            keyCharacteristics = listOf("Capsulated", "Motile", "Non-lactose fermenter", "Produces H₂S"),
            diseases = listOf("Enterocolitis", "Septicemia", "Food poisoning"),
            specimens = listOf("Stool", "Blood", "Vomitus", "Food sample"),
            diagnosticTechniques = listOf("Gram stain", "Culture", "Serology"),
            drugsOfChoice = listOf("Chloramphenicol", "Co-trimoxazole", "Ciprofloxacin"),
            slideRef = 22
        ),
        BacterialProfile(
            id = "y_pestis",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Yersinia pestis",
            groupLabel = "Zoonotic Pleomorphic Rods",
            stainAndMorphology = "Short pleomorphic Gram-negative rods with bipolar ('safety pin') staining",
            keyCharacteristics = listOf("Catalase+", "Oxidase-", "Non-motile", "Optimal growth at 30°C"),
            diseases = listOf("Bubonic plague", "Septicemic plague", "Pneumonic plague", "Meningitic plague"),
            specimens = listOf("Blood", "Sputum", "Bubo aspirate", "CSF"),
            diagnosticTechniques = listOf("Giemsa / Gram staining", "Culture"),
            drugsOfChoice = listOf("Gentamicin", "Streptomycin"),
            slideRef = 26
        ),
        BacterialProfile(
            id = "brucella_spp",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Brucella spp. (B. abortus, B. melitensis, B. suis)",
            groupLabel = "Zoonotic Coccobacilli",
            stainAndMorphology = "Small Gram-negative coccobacilli, non-capsulated",
            keyCharacteristics = listOf("Intracellular", "Non-motile", "Non-spore former", "Aerobic", "Oxidase positive"),
            diseases = listOf("Undulant fever (Brucellosis)"),
            specimens = listOf("Blood", "Pus"),
            diagnosticTechniques = listOf("Serology", "Gram staining", "Culture"),
            drugsOfChoice = listOf("Doxycycline", "Gentamicin", "Streptomycin"),
            slideRef = 30
        ),
        BacterialProfile(
            id = "h_influenzae",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Haemophilus influenzae",
            groupLabel = "Fastidious Coccobacilli",
            stainAndMorphology = "Small non-motile Gram-negative coccobacilli (some capsulated)",
            keyCharacteristics = listOf("Aerobic", "Non-spore former", "Fastidious"),
            diseases = listOf("Meningitis (<5 years)", "Pneumonia", "Acute epiglottitis", "Cellulitis"),
            specimens = listOf("CSF", "Nasopharyngeal / throat swab", "Bronchoalveolar lavage (BAL)", "Sputum", "Blood"),
            diagnosticTechniques = listOf("Gram stain", "Enriched culture"),
            drugsOfChoice = listOf("Ceftriaxone"),
            slideRef = 33
        ),
        BacterialProfile(
            id = "h_ducreyi",
            module = CourseModule.GRAM_NEGATIVE,
            species = "Haemophilus ducreyi",
            groupLabel = "Fastidious Coccobacilli",
            stainAndMorphology = "Small non-motile Gram-negative coccobacilli",
            keyCharacteristics = listOf("Aerobic", "Fastidious", "Non-spore former"),
            diseases = listOf("Chancroid (painful genital ulcers)"),
            specimens = listOf("Pus", "Aspirates"),
            diagnosticTechniques = listOf("Gram stain", "Culture"),
            drugsOfChoice = listOf("Ceftriaxone", "Co-trimoxazole", "Doxycycline"),
            slideRef = 33
        )
    )

    val slides: List<DocumentSlideSummary> = listOf(
        DocumentSlideSummary(1, "Concepts on Gram Negative Bacteria", SlideCategory.INTRODUCTION, listOf("Gram Negative Bacteria of Medical Importance", "Authors: Mr. Vianey and Dr. Anisia")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, learningObjectives),
        DocumentSlideSummary(3, "Definition of Gram Negative Bacteria", SlideCategory.DEFINITIONS, listOf("Appear red after losing primary stain and taking counter stain (dilute carbolfuchsin, safranin, or neutral red)")),
        DocumentSlideSummary(4, "Gram-Negative Bacteria of Medical Importance", SlideCategory.CLASSIFICATION, listOf("Neisseria, Salmonella, Shigella, E. coli, Haemophilus, Brucella, Yersinia pestis, Vibrio cholerae, Bordetella, Klebsiella")),
        DocumentSlideSummary(5, "Characteristics of Gram-Negative Cocci", SlideCategory.COCCI, listOf("Bean shaped diplococci, intracellular pathogens, oxidase+, catalase+, pili, non-motile, fastidious")),
        DocumentSlideSummary(6, "Neisseria gonorrhoeae & N. meningitidis", SlideCategory.COCCI, listOf("Diseases, specimens (HVS, CSF, blood, urethral/eye swabs), culture/Gram stain, drugs of choice")),
        DocumentSlideSummary(7, "Neisseria Micrograph", SlideCategory.CLINICAL, listOf("Gram-negative intracellular diplococci microscopic appearance")),
        DocumentSlideSummary(8, "GI Tract Bacilli (Enterobacteriaceae)", SlideCategory.CLASSIFICATION, listOf("E. coli, Salmonella spp., Shigella spp., Vibrio spp., Yersinia enterocolitica")),
        DocumentSlideSummary(9, "Respiratory Tract Pathogens", SlideCategory.CLASSIFICATION, listOf("Haemophilus influenzae, Pseudomonas aeruginosa, Klebsiella pneumoniae, Bordetella spp.")),
        DocumentSlideSummary(10, "Reticuloendothelial Organ Pathogens", SlideCategory.CLASSIFICATION, listOf("Brucella spp., Yersinia spp., E. coli, Mycobacterium bovis affecting liver, spleen, lymph nodes, marrow, lungs")),
        DocumentSlideSummary(11, "Zoonotic (Animal Source) Pathogens", SlideCategory.CLASSIFICATION, listOf("Brucella spp., Yersinia spp., Mycobacterium bovis, Borrelia burgdorferi")),
        DocumentSlideSummary(12, "Vibrio cholerae Characteristics", SlideCategory.BACILLI, listOf("Curved comma-shaped Gram-negative rod, oxidase+, motile, grows at pH 7.4–9.6, facultative anaerobe")),
        DocumentSlideSummary(13, "Vibrio cholerae Clinical Reference", SlideCategory.BACILLI, listOf("Causes Cholera; specimens: rectal swab, stool, vomitus, food; drugs: Tetracycline, Erythromycin, Doxycycline")),
        DocumentSlideSummary(14, "Vibrio cholerae Micrograph", SlideCategory.CLINICAL, listOf("Curved comma-shaped Gram-negative bacilli")),
        DocumentSlideSummary(15, "Escherichia coli Characteristics", SlideCategory.BACILLI, listOf("Motile, facultative anaerobe, grows at 44°C, lactose fermenter, non-spore forming, single or pairs")),
        DocumentSlideSummary(16, "E. coli Diseases, Specimens & Drugs", SlideCategory.BACILLI, listOf("UTI, Sepsis, Neonatal Meningitis, Diarrhoea; Drugs: Cotrimoxazole, Nitrofurantoin, Amoxicillin, Gentamicin")),
        DocumentSlideSummary(17, "E. coli Gram Stain Micrograph", SlideCategory.CLINICAL, listOf("Gram-negative rods singly and in pairs")),
        DocumentSlideSummary(18, "E. coli Culture & Microscopy", SlideCategory.CLINICAL, listOf("Diagnostic appearance of E. coli")),
        DocumentSlideSummary(19, "Shigella Species Overview", SlideCategory.BACILLI, listOf("S. boydii, S. dysenteriae, S. flexneri, S. sonnei; non-motile rods causing Shigellosis (dysentery)")),
        DocumentSlideSummary(20, "Salmonella Characteristics", SlideCategory.BACILLI, listOf("Non-spore forming short straight rods, mostly motile, H₂S producers, non-lactose fermenter")),
        DocumentSlideSummary(21, "Salmonella typhi Clinical Table", SlideCategory.BACILLI, listOf("Typhoid fever, meningitis, diarrhea, osteomyelitis; Widal serology; Chloramphenicol, Co-trimoxazole, Ciprofloxacin")),
        DocumentSlideSummary(22, "Salmonella paratyphi Clinical Table", SlideCategory.BACILLI, listOf("Capsulated; Enterocolitis, septicemia, food poisoning; Stool/blood/vomitus/food samples")),
        DocumentSlideSummary(23, "Salmonella & Shigella Visual Comparison", SlideCategory.CLINICAL, listOf("Microscopic and colony appearance")),
        DocumentSlideSummary(24, "Yersinia Species Introduction", SlideCategory.ZOONOTIC, listOf("Y. pestis, Y. pseudotuberculosis, Y. enterocolitica; short pleomorphic rods with bipolar staining")),
        DocumentSlideSummary(25, "Yersinia Biochemical Characteristics", SlideCategory.ZOONOTIC, listOf("Catalase positive, oxidase negative, non-motile, optimal growth at 30°C")),
        DocumentSlideSummary(26, "Yersinia pestis Clinical Reference", SlideCategory.ZOONOTIC, listOf("Bubonic, septicemic, pneumonic, meningitic plague; Bubo aspirate/blood/sputum/CSF; Gentamicin, Streptomycin")),
        DocumentSlideSummary(27, "Yersinia pestis Bipolar Staining", SlideCategory.CLINICAL, listOf("Giemsa-stained 'safety pin' bipolar appearance")),
        DocumentSlideSummary(28, "Plague Transmission & Pathology", SlideCategory.CLINICAL, listOf("Clinical forms of Y. pestis infection")),
        DocumentSlideSummary(29, "Brucella Group Characteristics", SlideCategory.ZOONOTIC, listOf("B. abortus, B. melitensis, B. suis; intracellular Gram-negative coccobacilli, aerobic, oxidase+, non-capsulated")),
        DocumentSlideSummary(30, "Brucella Clinical Reference", SlideCategory.ZOONOTIC, listOf("Causes Undulant fever; Blood & pus specimens; Serology, Gram stain, culture; Doxycycline, Gentamicin, Streptomycin")),
        DocumentSlideSummary(31, "Haemophilus Species Overview", SlideCategory.ZOONOTIC, listOf("H. influenzae & H. ducreyi; small non-motile, fastidious Gram-negative coccobacilli")),
        DocumentSlideSummary(32, "Haemophilus Growth Requirements", SlideCategory.ZOONOTIC, listOf("Fastidious aerobic/facultative coccobacilli; some strains capsulated")),
        DocumentSlideSummary(33, "H. influenzae & H. ducreyi Table", SlideCategory.ZOONOTIC, listOf("H. influenzae: Meningitis (<5 yrs), epiglottitis, pneumonia (Ceftriaxone); H. ducreyi: Chancroid")),
        DocumentSlideSummary(34, "Haemophilus Clinical Presentation", SlideCategory.CLINICAL, listOf("Clinical features including chancroid genital ulcers")),
        DocumentSlideSummary(35, "Quiz: Bordetella Species", SlideCategory.ASSESSMENT, listOf("Characteristics, diseases, transmission, and drugs of choice for Bordetella spp.")),
        DocumentSlideSummary(36, "Key Points Summary", SlideCategory.ASSESSMENT, listOf("Core takeaways across Gram-negative cocci and bacilli")),
        DocumentSlideSummary(37, "Evaluation Questions", SlideCategory.ASSESSMENT, listOf("GI Gram-negative bacteria; diseases caused by N. gonorrhoeae")),
        DocumentSlideSummary(38, "References", SlideCategory.ASSESSMENT, listOf("Lecture reference bibliography")),
        DocumentSlideSummary(39, "End of Session 4", SlideCategory.ASSESSMENT, listOf("Thank you — End of Gram-Negative Bacteria module"))
    )

    val questions: List<DocumentQuestion> = listOf(
        DocumentQuestion(
            id = "gn_q1",
            module = CourseModule.GRAM_NEGATIVE,
            number = 1,
            question = "Describe Bordetella spp.: characteristics, diseases caused, transmission, and drugs of choice",
            slideRef = 35,
            keyPoints = listOf(
                "Characteristics: Small, fastidious, strictly aerobic Gram-negative coccobacilli (e.g., Bordetella pertussis) affecting the respiratory tract.",
                "Disease caused: Whooping cough (pertussis) — severe paroxysmal coughing with inspiratory 'whoop'.",
                "Transmission: Respiratory droplets via coughing or sneezing from an infected person.",
                "Drugs of choice: Macrolides (Erythromycin, Azithromycin); Co-trimoxazole as an alternative."
            )
        ),
        DocumentQuestion(
            id = "gn_q2",
            module = CourseModule.GRAM_NEGATIVE,
            number = 2,
            question = "List the Gram-negative bacteria that commonly cause gastrointestinal tract diseases",
            slideRef = 37,
            keyPoints = listOf(
                "Escherichia coli",
                "Salmonella species (S. typhi, S. paratyphi)",
                "Shigella species (S. boydii, S. dysenteriae, S. flexneri, S. sonnei)",
                "Vibrio cholerae",
                "Yersinia enterocolitica"
            )
        ),
        DocumentQuestion(
            id = "gn_q3",
            module = CourseModule.GRAM_NEGATIVE,
            number = 3,
            question = "Mention the diseases caused by Neisseria gonorrhoeae",
            slideRef = 37,
            keyPoints = listOf(
                "Gonorrhea (urethritis / cervicitis)",
                "Conjunctivitis in infants (conjunctivitis neonatorum / ophthalmia neonatorum)",
                "Pelvic inflammatory disease (PID)",
                "Upper respiratory tract infections (URTIs)"
            )
        )
    )

    val quizItems: List<QuizItem> = listOf(
        QuizItem(
            id = "gn_quiz_1",
            module = CourseModule.GRAM_NEGATIVE,
            question = "What color do Gram-negative bacteria appear after taking the counterstain in Gram staining?",
            options = listOf("Blue-violet", "Red / pink", "Green", "Colorless"),
            correctIndex = 1,
            explanation = "Slide 3 defines Gram-negative bacteria as those appearing red after losing the primary stain and taking a counterstain (safranin, dilute carbolfuchsin, or neutral red).",
            slideRef = 3
        ),
        QuizItem(
            id = "gn_quiz_2",
            module = CourseModule.GRAM_NEGATIVE,
            question = "Which organism displays 'safety pin' bipolar staining on Giemsa stain and grows optimally at 30°C?",
            options = listOf("Vibrio cholerae", "Neisseria meningitidis", "Yersinia pestis", "Shigella sonnei"),
            correctIndex = 2,
            explanation = "Slides 24–27 highlight Yersinia pestis as short pleomorphic Gram-negative rods with characteristic bipolar ('safety pin') staining.",
            slideRef = 24
        ),
        QuizItem(
            id = "gn_quiz_3",
            module = CourseModule.GRAM_NEGATIVE,
            question = "Which growth condition is characteristic of Vibrio cholerae?",
            options = listOf(
                "Strictly anaerobic and spore-forming",
                "Alkaline-tolerant (pH 7.4–9.6) and oxidase positive",
                "Non-motile and lactose-fermenting",
                "Requires chocolate agar at 30°C only"
            ),
            correctIndex = 1,
            explanation = "Slide 12 notes Vibrio cholerae is a curved, comma-shaped, motile, oxidase-positive rod that tolerates alkaline pH (7.4–9.6).",
            slideRef = 12
        ),
        QuizItem(
            id = "gn_quiz_4",
            module = CourseModule.GRAM_NEGATIVE,
            question = "Which Gram-negative coccobacillus causes Undulant fever (brucellosis)?",
            options = listOf("Haemophilus ducreyi", "Brucella spp.", "Escherichia coli", "Klebsiella pneumoniae"),
            correctIndex = 1,
            explanation = "Slide 30 lists Undulant fever as the disease caused by Brucella spp. (B. abortus, B. melitensis, B. suis).",
            slideRef = 30
        ),
        QuizItem(
            id = "gn_quiz_5",
            module = CourseModule.GRAM_NEGATIVE,
            question = "Which drug of choice is listed for both Haemophilus influenzae meningitis (<5 yrs) and H. ducreyi chancroid?",
            options = listOf("Vancomycin", "Metronidazole", "Ceftriaxone", "Nitrofurantoin"),
            correctIndex = 2,
            explanation = "Slide 33 lists Ceftriaxone as the primary drug of choice for H. influenzae and one of the drugs of choice for H. ducreyi.",
            slideRef = 33
        )
    )
}
