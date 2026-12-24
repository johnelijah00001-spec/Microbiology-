package com.example.data

object GramPositiveModuleData {

    val learningObjectives: List<String> = listOf(
        "Define Gram positive bacteria",
        "List examples of Gram positive bacteria of medical importance",
        "Describe the basic cell wall structure of Gram positive bacteria",
        "Describe key characteristics of Gram positive cocci and bacilli",
        "Mention diseases caused, diagnostic techniques, and drugs of choice"
    )

    val keyTerms: List<KeyTerm> = listOf(
        KeyTerm(
            id = "gp_definition",
            module = CourseModule.GRAM_POSITIVE,
            term = "Gram Positive Bacteria",
            badge = "Staining Definition",
            definition = "Bacteria that appear blue, purple, or violet when stained by the Gram staining technique.",
            detailsTitle = "Primary Stains Retained",
            details = listOf(
                "Retain crystal violet, gentian violet, or methyl violet",
                "Thick peptidoglycan cell wall resists decolorization by alcohol/acetone"
            ),
            examples = listOf("Staphylococcus spp.", "Streptococcus spp.", "Bacillus spp.", "Clostridium spp."),
            slideRef = 3
        ),
        KeyTerm(
            id = "gp_cell_wall",
            module = CourseModule.GRAM_POSITIVE,
            term = "Gram-Positive Cell Wall",
            badge = "Structural Biology",
            definition = "Characterized by a thick peptidoglycan layer anchored with teichoic acids and lipoteichoic acids over a cytoplasmic phospholipid bilayer.",
            detailsTitle = "Core Components",
            details = listOf(
                "Peptidoglycan: N-acetylmuramic acid (NAM) + N-acetylglucosamine (NAG) with pentaglycine interbridge",
                "Teichoic acid: ribitol teichoic acid and glycerol teichoic acid",
                "Lipoteichoic acid present in all Gram-positive species",
                "Lacks the outer lipid membrane found in Gram-negative bacteria"
            ),
            examples = listOf("Thick peptidoglycan", "Teichoic acid", "Lipoteichoic acid"),
            slideRef = 5
        ),
        KeyTerm(
            id = "gp_catalase_coagulase",
            module = CourseModule.GRAM_POSITIVE,
            term = "Catalase & Coagulase Differentiation",
            badge = "Lab Identification",
            definition = "Core biochemical tests distinguishing Staphylococci (catalase+) from Streptococci (catalase-) and S. aureus (coagulase+) from other Staphylococci.",
            detailsTitle = "Diagnostic Branching",
            details = listOf(
                "Catalase test breaks down H₂O₂ into water and oxygen bubbles: (+) Staphylococci vs (-) Streptococci",
                "Coagulase test clots plasma: (+) Staphylococcus aureus vs (-) CoNS",
                "Novobiocin susceptibility separates CoNS: Sensitive (S. epidermidis, S. haemolyticus) vs Resistant (S. saprophyticus)"
            ),
            examples = listOf("Catalase+", "Coagulase+", "Novobiocin sensitivity"),
            slideRef = 12
        )
    )

    val classificationGroups: List<LabClassificationGroup> = listOf(
        LabClassificationGroup(
            id = "gp_staph_flowchart",
            module = CourseModule.GRAM_POSITIVE,
            title = "Gram-Positive Cocci Flowchart",
            badge = "Slides 10–13",
            description = "Stepwise laboratory separation of clusters vs chains and species identification.",
            items = listOf(
                "Microscopy: Cocci in clusters (Staphylococcus) vs cocci in chains (Streptococcus)",
                "Catalase (+): Staphylococcus spp. → Coagulase (+) = S. aureus",
                "Coagulase (-): Novobiocin sensitive = S. epidermidis / S. haemolyticus; Novobiocin resistant = S. saprophyticus",
                "Catalase (-): Streptococcus spp. & Enterococcus"
            ),
            slideRef = 12
        ),
        LabClassificationGroup(
            id = "gp_hemolysis",
            module = CourseModule.GRAM_POSITIVE,
            title = "Streptococcal Hemolysis on Blood Agar",
            badge = "Slides 23–24",
            description = "Classification based on red blood cell lysis patterns around colonies.",
            items = listOf(
                "Alpha (α) hemolysis — partial hemolysis / greenish zone (S. pneumoniae, viridans streptococci)",
                "Beta (β) hemolysis — complete clear zone of hemolysis (S. pyogenes, S. agalactiae)",
                "Gamma (γ) hemolysis — no hemolysis (Enterococcus faecalis)"
            ),
            slideRef = 23
        ),
        LabClassificationGroup(
            id = "gp_lancefield",
            module = CourseModule.GRAM_POSITIVE,
            title = "Lancefield Serological Grouping",
            badge = "Slide 25",
            description = "Classification of beta-hemolytic streptococci using cell wall C-carbohydrate antigens (A–V).",
            items = listOf(
                "Group A Streptococcus (GAS): Streptococcus pyogenes",
                "Group B Streptococcus (GBS): Streptococcus agalactiae"
            ),
            slideRef = 25
        ),
        LabClassificationGroup(
            id = "gp_spore_bacilli",
            module = CourseModule.GRAM_POSITIVE,
            title = "Spore-Forming Gram-Positive Bacilli",
            badge = "Slides 35–44",
            description = "Key comparison between anaerobic Clostridium and strictly aerobic Bacillus species.",
            items = listOf(
                "Clostridium spp.: Anaerobic, potent exotoxins; C. tetani forms terminal drumstick spores",
                "Bacillus spp.: Strictly aerobic saprophytes; B. anthracis forms central spores outside the host"
            ),
            slideRef = 36
        )
    )

    val bacterialProfiles: List<BacterialProfile> = listOf(
        BacterialProfile(
            id = "s_aureus",
            module = CourseModule.GRAM_POSITIVE,
            species = "Staphylococcus aureus",
            groupLabel = "Catalase+, Coagulase+ Cocci",
            stainAndMorphology = "Round Gram-positive cocci arranged in grape-like clusters",
            keyCharacteristics = listOf("Catalase+", "Coagulase+ (clots plasma, resists phagocytosis)", "Produces beta-lactamase"),
            diseases = listOf("Abscesses", "Food poisoning", "Toxic shock syndrome", "Surgical wound infections", "Septicaemia", "Cellulitis", "Osteomyelitis", "Impetigo", "Endocarditis", "Scalded skin syndrome"),
            specimens = listOf("Pus", "Blood", "Body fluids"),
            diagnosticTechniques = listOf("Gram stain (clusters)", "Culture", "Catalase & Coagulase tests"),
            drugsOfChoice = listOf("Cloxacillin", "Penicillin", "Erythromycin", "Azithromycin", "Ceftriaxone (sensitivity-dependent)"),
            slideRef = 14
        ),
        BacterialProfile(
            id = "s_epidermidis",
            module = CourseModule.GRAM_POSITIVE,
            species = "Staphylococcus epidermidis",
            groupLabel = "Coagulase-Negative Cocci",
            stainAndMorphology = "Gram-positive cocci in clusters",
            keyCharacteristics = listOf("Catalase+", "Coagulase-", "Novobiocin sensitive", "Forms biofilms on prosthetic devices"),
            diseases = listOf("Neonatal sepsis", "Endocarditis on prosthetic heart valves", "UTI", "Surgical wound infection", "Meningitis"),
            specimens = listOf("Blood", "Urine", "CSF", "Wound swab"),
            diagnosticTechniques = listOf("Culture", "Gram stain", "Novobiocin disc test"),
            drugsOfChoice = listOf("Vancomycin + Rifampicin"),
            slideRef = 15
        ),
        BacterialProfile(
            id = "s_saprophyticus",
            module = CourseModule.GRAM_POSITIVE,
            species = "Staphylococcus saprophyticus",
            groupLabel = "Coagulase-Negative Cocci",
            stainAndMorphology = "Gram-positive cocci in clusters",
            keyCharacteristics = listOf("Catalase+", "Coagulase-", "Novobiocin resistant"),
            diseases = listOf("Urinary tract infection (UTI)"),
            specimens = listOf("Urine", "Blood", "High vaginal swab (HVS)"),
            diagnosticTechniques = listOf("Urine culture", "Gram stain", "Novobiocin disc test"),
            drugsOfChoice = listOf("Penicillin G + Gentamycin"),
            slideRef = 16
        ),
        BacterialProfile(
            id = "s_pyogenes",
            module = CourseModule.GRAM_POSITIVE,
            species = "Streptococcus pyogenes (Group A)",
            groupLabel = "Beta-Hemolytic Chains",
            stainAndMorphology = "Gram-positive cocci in chains, non-motile, non-spore forming",
            keyCharacteristics = listOf("Catalase-", "Beta-hemolytic", "Lancefield Group A"),
            diseases = listOf("Pharyngitis (URTI)", "Cellulitis", "Necrotizing fasciitis", "Immunological sequelae: Rheumatic fever & Glomerulonephritis"),
            specimens = listOf("Throat swabs", "Urine", "Blood"),
            diagnosticTechniques = listOf("Culture (blood agar)", "Gram stain", "Serology"),
            drugsOfChoice = listOf("Penicillin G", "Erythromycin", "Azithromycin"),
            slideRef = 26
        ),
        BacterialProfile(
            id = "s_pneumoniae",
            module = CourseModule.GRAM_POSITIVE,
            species = "Streptococcus pneumoniae",
            groupLabel = "Alpha-Hemolytic Diplococci",
            stainAndMorphology = "Gram-positive lancet-shaped diplococci / short chains",
            keyCharacteristics = listOf("Catalase-", "Alpha-hemolytic on blood agar", "Capsulated"),
            diseases = listOf("Pneumonia", "Meningitis", "Otitis media", "Sinusitis"),
            specimens = listOf("CSF", "Pus", "Blood", "Sputum"),
            diagnosticTechniques = listOf("Gram stain", "Blood agar culture"),
            drugsOfChoice = listOf("Penicillin G", "Chloramphenicol", "Benzylpenicillin", "Cloxacillin", "Ceftriaxone"),
            slideRef = 27
        ),
        BacterialProfile(
            id = "s_agalactiae",
            module = CourseModule.GRAM_POSITIVE,
            species = "Streptococcus agalactiae (Group B)",
            groupLabel = "Beta-Hemolytic Chains",
            stainAndMorphology = "Gram-positive cocci in chains",
            keyCharacteristics = listOf("Catalase-", "Lancefield Group B", "Early (<1 wk) & Late (>1 wk) neonatal sepsis"),
            diseases = listOf("Neonatal meningitis", "Neonatal sepsis"),
            specimens = listOf("CSF", "Blood"),
            diagnosticTechniques = listOf("Culture", "Gram stain", "Lancefield serology"),
            drugsOfChoice = listOf("Chloramphenicol", "Benzylpenicillin", "Cloxacillin", "Ceftriaxone"),
            slideRef = 28
        ),
        BacterialProfile(
            id = "c_tetani",
            module = CourseModule.GRAM_POSITIVE,
            species = "Clostridium tetani",
            groupLabel = "Anaerobic Spore-Forming Rods",
            stainAndMorphology = "Gram-positive rods with terminal round ('drumstick') spores",
            keyCharacteristics = listOf("Strictly anaerobic", "Potent neurotoxin (tetanospasmin)", "Soil habitat"),
            diseases = listOf("Tetanus"),
            specimens = listOf("Pus", "Infected tissue"),
            diagnosticTechniques = listOf("Clinical diagnosis", "Gram stain (drumstick spores)", "Anaerobic culture"),
            drugsOfChoice = listOf("Metronidazole", "Penicillin G"),
            slideRef = 37
        ),
        BacterialProfile(
            id = "c_perfringens",
            module = CourseModule.GRAM_POSITIVE,
            species = "Clostridium perfringens",
            groupLabel = "Anaerobic Spore-Forming Rods",
            stainAndMorphology = "Boxcar-shaped Gram-positive spore-forming bacilli",
            keyCharacteristics = listOf("Anaerobic", "Produces alpha-toxin and enterotoxin"),
            diseases = listOf("Gas gangrene (myonecrosis)", "Food poisoning"),
            specimens = listOf("Wound exudate / tissue", "Stool", "Food"),
            diagnosticTechniques = listOf("Gram stain", "Anaerobic culture"),
            drugsOfChoice = listOf("Penicillin", "Metronidazole", "Clindamycin"),
            slideRef = 39
        ),
        BacterialProfile(
            id = "c_botulinum",
            module = CourseModule.GRAM_POSITIVE,
            species = "Clostridium botulinum",
            groupLabel = "Anaerobic Spore-Forming Rods",
            stainAndMorphology = "Gram-positive spore-forming anaerobic bacilli",
            keyCharacteristics = listOf("Strictly anaerobic", "Produces potent botulinum neurotoxin"),
            diseases = listOf("Botulism"),
            specimens = listOf("Food", "Stool"),
            diagnosticTechniques = listOf("Toxin detection", "Anaerobic culture"),
            drugsOfChoice = listOf("Penicillin (plus antitoxin support)"),
            slideRef = 40
        ),
        BacterialProfile(
            id = "c_difficile",
            module = CourseModule.GRAM_POSITIVE,
            species = "Clostridium difficile",
            groupLabel = "Anaerobic Spore-Forming Rods",
            stainAndMorphology = "Gram-positive spore-forming bacilli",
            keyCharacteristics = listOf("Anaerobic gut pathogen", "Associated with antibiotic-induced dysbiosis"),
            diseases = listOf("Gastroenteritis", "Pseudomembranous colitis"),
            specimens = listOf("Stool"),
            diagnosticTechniques = listOf("Stool toxin assay", "Anaerobic culture"),
            drugsOfChoice = listOf("Vancomycin", "Metronidazole"),
            slideRef = 40
        ),
        BacterialProfile(
            id = "b_anthracis",
            module = CourseModule.GRAM_POSITIVE,
            species = "Bacillus anthracis",
            groupLabel = "Aerobic Spore-Forming Rods",
            stainAndMorphology = "Large Gram-positive rods; central spores formed outside the host",
            keyCharacteristics = listOf("Strictly aerobic", "Saprophytic origin", "Zoonotic reservoir (cattle, sheep, goats, pigs)"),
            diseases = listOf("Cutaneous anthrax", "Enteric anthrax", "Pulmonary anthrax", "Meningitis"),
            specimens = listOf("Pus", "Blood", "Sputum", "CSF"),
            diagnosticTechniques = listOf("Gram stain", "Aerobic culture"),
            drugsOfChoice = listOf("Penicillin", "Streptomycin", "Cotrimoxazole"),
            slideRef = 42
        )
    )

    val slides: List<DocumentSlideSummary> = listOf(
        DocumentSlideSummary(1, "Gram Positive Bacteria of Medical Importance", SlideCategory.INTRODUCTION, listOf("Authors: Mr. Vianey and Dr. Anisia")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, learningObjectives),
        DocumentSlideSummary(3, "Definition of Gram Positive Bacteria", SlideCategory.DEFINITIONS, listOf("Appear blue/purple/violet by retaining crystal violet, gentian violet, or methyl violet")),
        DocumentSlideSummary(4, "Examples of Medically Important Species", SlideCategory.CLASSIFICATION, listOf("Staphylococci, Streptococci, Corynebacterium, Listeria, Pneumococcus, Bacillus, Clostridium")),
        DocumentSlideSummary(5, "Gram-Positive Cell Wall Structure", SlideCategory.STRUCTURE, listOf("Thick peptidoglycan (NAM + NAG with pentaglycine interbridge), teichoic acid, lipoteichoic acid")),
        DocumentSlideSummary(6, "Peptidoglycan Cross-Linking Diagram", SlideCategory.STRUCTURE, listOf("Molecular architecture providing structural rigidity and stain retention")),
        DocumentSlideSummary(7, "Teichoic & Lipoteichoic Acid Layers", SlideCategory.STRUCTURE, listOf("Ribitol and glycerol teichoic acids anchored to cell wall and plasma membrane")),
        DocumentSlideSummary(8, "Gram-Positive vs Gram-Negative Cell Wall", SlideCategory.STRUCTURE, listOf("Thick peptidoglycan vs thin peptidoglycan + outer membrane + periplasmic space")),
        DocumentSlideSummary(9, "Mechanism of Gram Stain Retention", SlideCategory.STRUCTURE, listOf("Thick dehydrated peptidoglycan traps crystal violet-iodine complex")),
        DocumentSlideSummary(10, "Staphylococcus General Characteristics", SlideCategory.COCCI, listOf("Cocci in clusters, catalase positive, produce beta-lactamase; S. aureus is coagulase positive")),
        DocumentSlideSummary(11, "Clinical Grouping of Staphylococci", SlideCategory.COCCI, listOf("Coagulase-positive (S. aureus) vs Coagulase-negative Staphylococci")),
        DocumentSlideSummary(12, "Gram-Positive Cocci Identification Flowchart", SlideCategory.CLASSIFICATION, listOf("Catalase -> Coagulase -> Novobiocin sensitivity pathway")),
        DocumentSlideSummary(13, "Staphylococcus vs Streptococcus Micrograph", SlideCategory.CLINICAL, listOf("Clusters (Staphylococcus) compared with chains (Streptococcus)")),
        DocumentSlideSummary(14, "Staphylococcus aureus Profile", SlideCategory.COCCI, listOf("Abscesses, food poisoning, TSS, osteomyelitis, impetigo, endocarditis; Cloxacillin/Penicillin/Azithromycin")),
        DocumentSlideSummary(15, "Staphylococcus epidermidis Profile", SlideCategory.COCCI, listOf("Prosthetic valve endocarditis, neonatal sepsis, UTI, meningitis; Vancomycin + Rifampicin")),
        DocumentSlideSummary(16, "Staphylococcus saprophyticus Profile", SlideCategory.COCCI, listOf("UTI; Penicillin G + Gentamycin")),
        DocumentSlideSummary(17, "Staphylococcal Osteomyelitis", SlideCategory.CLINICAL, listOf("Bone infection clinical & radiographic illustration")),
        DocumentSlideSummary(18, "Exfoliative Toxin Skin Separation", SlideCategory.CLINICAL, listOf("Mechanism of epidermal splitting by S. aureus toxins")),
        DocumentSlideSummary(19, "Staphylococcal Scalded Skin Syndrome", SlideCategory.CLINICAL, listOf("Clinical manifestation in infants/children")),
        DocumentSlideSummary(20, "Toxic Shock Syndrome", SlideCategory.CLINICAL, listOf("Systemic toxin-mediated presentation")),
        DocumentSlideSummary(21, "Pustular Impetigo", SlideCategory.CLINICAL, listOf("Superficial skin infection caused by S. aureus")),
        DocumentSlideSummary(22, "Streptococci General Characteristics", SlideCategory.COCCI, listOf("Gram-positive cocci in short/long chains, non-motile, non-spore forming, catalase negative")),
        DocumentSlideSummary(23, "Classification by Hemolysis", SlideCategory.CLASSIFICATION, listOf("Alpha (partial), Beta (complete), Gamma (none) on blood agar")),
        DocumentSlideSummary(24, "Blood Agar Hemolysis Visual Guide", SlideCategory.CLINICAL, listOf("Alpha, Beta, and Gamma hemolysis colony appearance")),
        DocumentSlideSummary(25, "Lancefield Serological Grouping", SlideCategory.CLASSIFICATION, listOf("C-carbohydrate antigens A–V: Group A (S. pyogenes) & Group B (S. agalactiae)")),
        DocumentSlideSummary(26, "Streptococcus pyogenes Profile", SlideCategory.COCCI, listOf("Pharyngitis, cellulitis, rheumatic fever, glomerulonephritis; Penicillin G, Erythromycin, Azithromycin")),
        DocumentSlideSummary(27, "Streptococcus pneumoniae Profile", SlideCategory.COCCI, listOf("Pneumonia, meningitis, otitis media, sinusitis; Penicillin G, Ceftriaxone, Chloramphenicol")),
        DocumentSlideSummary(28, "Streptococcus agalactiae Profile", SlideCategory.COCCI, listOf("Neonatal meningitis & sepsis; CSF/Blood specimens")),
        DocumentSlideSummary(29, "S. pyogenes Entry & Spread Diagram", SlideCategory.CLINICAL, listOf("Pathways of local invasion and immune sequelae")),
        DocumentSlideSummary(30, "Streptococcal Pharyngitis", SlideCategory.CLINICAL, listOf("Tonsillar exudate and palatal petechiae")),
        DocumentSlideSummary(31, "Necrotizing Fasciitis", SlideCategory.CLINICAL, listOf("Rapidly progressive deep soft-tissue infection")),
        DocumentSlideSummary(32, "Severe Soft Tissue Ulceration", SlideCategory.CLINICAL, listOf("Clinical ulcer lesion presentation")),
        DocumentSlideSummary(33, "Cellulitis & Foot Ulcer", SlideCategory.CLINICAL, listOf("Bacterial skin and soft-tissue infection")),
        DocumentSlideSummary(34, "Neonatal Group B Streptococcal Disease", SlideCategory.CLINICAL, listOf("Early-onset (<1 week) vs Late-onset (>1 week) GBS infection")),
        DocumentSlideSummary(35, "Gram-Positive Bacilli (Rods) Overview", SlideCategory.BACILLI, listOf("Clostridium, Bacillus, Corynebacterium, Listeria, Lactobacillus, Actinomyces")),
        DocumentSlideSummary(36, "Clostridium General Characteristics", SlideCategory.SPORE_FORMERS, listOf("Anaerobic spore-forming rods found in soil and gut; produce potent exotoxins")),
        DocumentSlideSummary(37, "Clostridium tetani Profile", SlideCategory.SPORE_FORMERS, listOf("Terminal round spores, strictly anaerobic; causes Tetanus; Metronidazole & Penicillin G")),
        DocumentSlideSummary(38, "Clostridium tetani 'Drumstick' Micrograph", SlideCategory.CLINICAL, listOf("Characteristic terminal spore morphology")),
        DocumentSlideSummary(39, "Clostridium perfringens Profile", SlideCategory.SPORE_FORMERS, listOf("Causes Gas gangrene & food poisoning; Penicillin, Metronidazole, Clindamycin")),
        DocumentSlideSummary(40, "C. botulinum & C. difficile", SlideCategory.SPORE_FORMERS, listOf("Botulism (Penicillin) and Pseudomembranous colitis (Vancomycin, Metronidazole)")),
        DocumentSlideSummary(41, "Bacillus Species Characteristics", SlideCategory.SPORE_FORMERS, listOf("Saprophytic Gram-positive rods, central spores formed outside host, strictly aerobic")),
        DocumentSlideSummary(42, "Bacillus anthracis Profile", SlideCategory.SPORE_FORMERS, listOf("Cutaneous, enteric, pulmonary anthrax & meningitis; Penicillin, Streptomycin, Cotrimoxazole")),
        DocumentSlideSummary(43, "Anthrax Clinical Forms", SlideCategory.CLINICAL, listOf("Cutaneous eschar and systemic manifestations")),
        DocumentSlideSummary(44, "Bacillus anthracis Microscopy", SlideCategory.CLINICAL, listOf("Large box-shaped bacilli in chains")),
        DocumentSlideSummary(45, "Summary Table of Species", SlideCategory.ASSESSMENT, listOf("Comparison across Staphylococcus, Streptococcus, Clostridium, and Bacillus")),
        DocumentSlideSummary(46, "Key Points Summary", SlideCategory.ASSESSMENT, listOf("Cell wall retention, catalase/coagulase differentiation, spore-forming bacilli")),
        DocumentSlideSummary(47, "End of Presentation", SlideCategory.ASSESSMENT, listOf("Thank you — End of Gram-Positive Bacteria module"))
    )

    val questions: List<DocumentQuestion> = listOf(
        DocumentQuestion(
            id = "gp_q1",
            module = CourseModule.GRAM_POSITIVE,
            number = 1,
            question = "Why do Gram-positive bacteria stain blue, purple, or violet in the Gram stain?",
            slideRef = 5,
            keyPoints = listOf(
                "They possess a thick peptidoglycan layer cross-linked by pentaglycine interbridges along with teichoic and lipoteichoic acids.",
                "Because they lack an outer lipid membrane, alcohol/acetone dehydrates the thick peptidoglycan and traps the primary crystal violet-iodine complex."
            )
        ),
        DocumentQuestion(
            id = "gp_q2",
            module = CourseModule.GRAM_POSITIVE,
            number = 2,
            question = "How do you differentiate Staphylococcus species from Streptococcus species, and distinguish S. aureus, S. epidermidis, and S. saprophyticus?",
            slideRef = 12,
            keyPoints = listOf(
                "Catalase test: Staphylococci (clusters) are catalase-positive; Streptococci (chains) are catalase-negative.",
                "Coagulase test: Coagulase-positive = Staphylococcus aureus.",
                "Novobiocin test on coagulase-negative strains: Sensitive = S. epidermidis / S. haemolyticus; Resistant = S. saprophyticus."
            )
        ),
        DocumentQuestion(
            id = "gp_q3",
            module = CourseModule.GRAM_POSITIVE,
            number = 3,
            question = "Compare Clostridium tetani and Bacillus anthracis in oxygen requirement, spore shape/position, and treatment.",
            slideRef = 45,
            keyPoints = listOf(
                "C. tetani: Strictly anaerobic; terminal round ('drumstick') spores; causes tetanus; treated with Metronidazole and Penicillin G.",
                "B. anthracis: Strictly aerobic; central spores formed outside the host; causes cutaneous/enteric/pulmonary anthrax and meningitis; treated with Penicillin, Streptomycin, or Cotrimoxazole."
            )
        )
    )

    val quizItems: List<QuizItem> = listOf(
        QuizItem(
            id = "gp_quiz_1",
            module = CourseModule.GRAM_POSITIVE,
            question = "Which cell wall component is thick in Gram-positive bacteria and retains crystal violet?",
            options = listOf("Lipopolysaccharide (LPS)", "Peptidoglycan", "Porin outer membrane", "Mycolic capsule only"),
            correctIndex = 1,
            explanation = "Slides 5–9 explain that the thick peptidoglycan layer (alongside teichoic and lipoteichoic acids) retains the primary violet stain.",
            slideRef = 5
        ),
        QuizItem(
            id = "gp_quiz_2",
            module = CourseModule.GRAM_POSITIVE,
            question = "A catalase-positive, coagulase-negative Gram-positive coccus isolated from urine is novobiocin-resistant. Which organism is it?",
            options = listOf("Staphylococcus aureus", "Staphylococcus epidermidis", "Staphylococcus saprophyticus", "Streptococcus pyogenes"),
            correctIndex = 2,
            explanation = "The Slide 12 identification flowchart identifies coagulase-negative, novobiocin-resistant Staphylococci as S. saprophyticus (a common cause of UTI).",
            slideRef = 12
        ),
        QuizItem(
            id = "gp_quiz_3",
            module = CourseModule.GRAM_POSITIVE,
            question = "Which streptococcal species shows alpha (partial) hemolysis on blood agar and causes meningitis, pneumonia, and otitis media?",
            options = listOf("Streptococcus pyogenes", "Streptococcus pneumoniae", "Streptococcus agalactiae", "Enterococcus faecalis"),
            correctIndex = 1,
            explanation = "Slides 23 and 27 show Streptococcus pneumoniae is alpha-hemolytic and causes pneumonia, meningitis, otitis media, and sinusitis.",
            slideRef = 27
        ),
        QuizItem(
            id = "gp_quiz_4",
            module = CourseModule.GRAM_POSITIVE,
            question = "Which organism causes pseudomembranous colitis and is treated with Vancomycin or Metronidazole?",
            options = listOf("Clostridium tetani", "Clostridium botulinum", "Clostridium difficile", "Bacillus anthracis"),
            correctIndex = 2,
            explanation = "Slide 40 specifies Clostridium difficile causes gastroenteritis and pseudomembranous colitis, with Vancomycin and Metronidazole as drugs of choice.",
            slideRef = 40
        ),
        QuizItem(
            id = "gp_quiz_5",
            module = CourseModule.GRAM_POSITIVE,
            question = "Which statement accurately describes Bacillus anthracis?",
            options = listOf(
                "Strictly anaerobic with terminal drumstick spores",
                "Strictly aerobic with central spores formed outside the host",
                "Gram-positive cocci in clusters that are catalase negative",
                "Non-spore forming obligate intracellular coccobacillus"
            ),
            correctIndex = 1,
            explanation = "Slides 41–42 describe Bacillus species as strictly aerobic spore-forming rods whose central spores form outside the host.",
            slideRef = 41
        )
    )
}
