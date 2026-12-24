package com.example.data

object BacteriaStructureModuleData {

    val learningObjectives = listOf(
        "Define bacteriology, prokaryotic cell, eukaryotic cell, and bacteria.",
        "Describe general characteristics of prokaryotic cells and bacterial cell parts with functions.",
        "Compare and contrast prokaryotic and eukaryotic cells (differences and similarities).",
        "Classify bacteria using morphology, Gram stain, spore formation, oxygen requirements, biochemistry, flagella, and pathogenicity."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Bacteria Cell Structure and Classification", SlideCategory.INTRODUCTION, listOf("Presented by Mr. Vianey and Dr. Anisia (Session 1B).")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Definitions, prokaryotic traits, bacterial organelles, eukaryote comparison, and classification criteria.")),
        DocumentSlideSummary(3, "Definition of Terms I", SlideCategory.DEFINITIONS, listOf("Bacteriology is the study of bacteria; prokaryotic cells lack a true nucleus and membrane-bound organelles.")),
        DocumentSlideSummary(4, "Definition of Terms II", SlideCategory.DEFINITIONS, listOf("Eukaryotic cells possess a true nucleus and membrane-bound organelles (animals, plants, fungi, Protoctista).")),
        DocumentSlideSummary(5, "Definition of Terms III: Bacteria", SlideCategory.DEFINITIONS, listOf("Microscopic single-celled prokaryotic organisms found across soil, water, air, and living hosts.")),
        DocumentSlideSummary(6, "Characteristics of Prokaryotic Cells I", SlideCategory.STRUCTURE, listOf("No true nucleus (DNA floats in cytoplasm), unicellular or colonial, and peptidoglycan cell wall.")),
        DocumentSlideSummary(7, "Characteristics of Prokaryotic Cells II", SlideCategory.STRUCTURE, listOf("Shapes include coccus, bacillus, spiral, and spirochaetes; asexual reproduction via binary fission; motile via flagella.")),
        DocumentSlideSummary(8, "Characteristics of Prokaryotic Cells III", SlideCategory.STRUCTURE, listOf("Thrive in extreme habitats, contain 70S ribosomes, and span harmful pathogens to beneficial gut flora.")),
        DocumentSlideSummary(9, "Bacterial Cell Parts Overview", SlideCategory.STRUCTURE, listOf("Core structures: cell wall, plasma membrane, cytoplasm, nucleoid, plasmids, ribosomes, flagella, pili, and capsule.")),
        DocumentSlideSummary(10, "Cell Wall Structure & Function", SlideCategory.STRUCTURE, listOf("Outermost peptidoglycan/mucopeptide supporting layer giving shape, osmotic stability, and division support.")),
        DocumentSlideSummary(11, "Cytoplasmic Membrane & Cytoplasm", SlideCategory.STRUCTURE, listOf("Elastic lipoprotein bilayer regulating transport and secreting enzymes; gel-like cytoplasm holds ribosomes and metabolites.")),
        DocumentSlideSummary(12, "Diagram: Bacterial Cell Anatomy", SlideCategory.CLINICAL, listOf("Labeled schematic highlighting capsule, cell wall, plasma membrane, mesosome, nucleoid, plasmid, pili, and flagellum.")),
        DocumentSlideSummary(13, "Nucleoid & Plasmid", SlideCategory.STRUCTURE, listOf("Nucleoid stores bacterial DNA/RNA governing mutation; plasmids are small circular DNA conferring antibiotic/UV resistance.")),
        DocumentSlideSummary(14, "Ribosomes & Flagella", SlideCategory.STRUCTURE, listOf("70S cytoplasmic ribosomes synthesize proteins; contractile filamentous flagella provide motility.")),
        DocumentSlideSummary(15, "Pili (Fimbriae) & Capsule", SlideCategory.STRUCTURE, listOf("Pili mediate adhesion and genetic exchange; gelatinous capsules protect against desiccation, immunity, and lytic enzymes.")),
        DocumentSlideSummary(16, "Inclusion Bodies & Endospores", SlideCategory.STRUCTURE, listOf("Inclusion bodies store nutrients; endospores are tough dormant structures surviving extreme heat and drying.")),
        DocumentSlideSummary(17, "Summary Table of Cell Functions", SlideCategory.STRUCTURE, listOf("Quick reference pairing each bacterial organelle with its protective, metabolic, or genetic role.")),
        DocumentSlideSummary(18, "Eukaryotic Cell Characteristics I", SlideCategory.STRUCTURE, listOf("True nuclear envelope, mitochondria, ER, Golgi apparatus, lysosomes, and chloroplasts in plants/algae.")),
        DocumentSlideSummary(19, "Eukaryotic Cell Characteristics II", SlideCategory.STRUCTURE, listOf("Cytoskeleton (microtubules, microfilaments), multicellular specialization, compartmentalization, and 10–100 µm size.")),
        DocumentSlideSummary(20, "Prokaryote vs Eukaryote Differences I", SlideCategory.CLASSIFICATION, listOf("Contrasts nuclear membrane, peptidoglycan vs cellulose/chitin walls, and absence vs presence of mitochondria.")),
        DocumentSlideSummary(21, "Prokaryote vs Eukaryote Differences II", SlideCategory.CLASSIFICATION, listOf("Compares chromosome location, asexual binary fission vs mitosis/meiosis, and motility structures.")),
        DocumentSlideSummary(22, "Prokaryote vs Eukaryote Summary Table", SlideCategory.CLASSIFICATION, listOf("Side-by-side trait comparison including 70S vs 80S ribosomes, size, and organelles.")),
        DocumentSlideSummary(23, "Structural Contrast Notes", SlideCategory.CLASSIFICATION, listOf("Highlights cytoplasmic DNA organization versus compartmentalized eukaryotic nuclei.")),
        DocumentSlideSummary(24, "Diagram: Eukaryotic vs Prokaryotic Cell", SlideCategory.CLINICAL, listOf("Visual side-by-side comparison of organelle complexity and cell size.")),
        DocumentSlideSummary(25, "Similarities Between Cell Types I", SlideCategory.STRUCTURE, listOf("Both share a selective lipid-bilayer cell membrane, cytoplasm, and DNA as genetic material.")),
        DocumentSlideSummary(26, "Similarities Between Cell Types II", SlideCategory.STRUCTURE, listOf("Both utilize ribosomes for protein synthesis, perform core metabolism, and divide to reproduce.")),
        DocumentSlideSummary(27, "Criteria for Bacterial Classification", SlideCategory.CLASSIFICATION, listOf("Seven criteria: morphology, Gram stain, spores, oxygen need, biochemistry, flagella, and pathogenicity.")),
        DocumentSlideSummary(28, "Overview of Classification Framework", SlideCategory.CLASSIFICATION, listOf("Links phenotypic microscopy and biochemical testing to clinical bacterial identification.")),
        DocumentSlideSummary(29, "Criterion 1: Cocci Arrangements", SlideCategory.COCCI, listOf("Spherical cocci grouped as diplococci (gonococci), chains (Streptococci), or clusters (Staphylococci).")),
        DocumentSlideSummary(30, "Criterion 1: Bacilli Arrangements", SlideCategory.BACILLI, listOf("Rod-shaped bacilli in chains (Streptobacilli), branching (Lactobacilli), masses (M. leprae), or palisades (C. diphtheriae).")),
        DocumentSlideSummary(31, "Criterion 1: Comma & Spiral Bacteria", SlideCategory.CLASSIFICATION, listOf("Curved comma rods (Vibrio cholerae) and flexible coiled spirochaetes/spirilla (Treponema, Borrelia, Spirillum minus).")),
        DocumentSlideSummary(32, "Morphology Diagram: Cocci & Bacilli", SlideCategory.CLINICAL, listOf("Illustrated arrangements including tetrads, sarcinae, diplococci, streptococci, and staphylococci.")),
        DocumentSlideSummary(33, "Morphology Diagram: Spiral & Pleomorphic", SlideCategory.CLINICAL, listOf("Visual comparison of vibrios, spirilla, spirochaetes, and pleomorphic shapes.")),
        DocumentSlideSummary(34, "Micrograph: Staphylococci Clusters", SlideCategory.CLINICAL, listOf("Gram-positive purple grape-like coccal clusters.")),
        DocumentSlideSummary(35, "Micrograph: Streptococci Chains", SlideCategory.CLINICAL, listOf("Gram-positive spherical cocci arranged in chains.")),
        DocumentSlideSummary(36, "Micrograph: Diplococci Pairs", SlideCategory.CLINICAL, listOf("Paired cocci morphology characteristic of gonococci and pneumococci.")),
        DocumentSlideSummary(37, "Micrograph: Rod-Shaped Bacilli", SlideCategory.CLINICAL, listOf("Elongated cylindrical bacilli seen under light microscopy.")),
        DocumentSlideSummary(38, "Micrograph: Corynebacterium Palisades", SlideCategory.CLINICAL, listOf("Angular V/L and Chinese-letter palisade arrangement of Corynebacterium diphtheriae.")),
        DocumentSlideSummary(39, "Micrograph: Streptobacilli Chains", SlideCategory.CLINICAL, listOf("End-to-end chains of rod-shaped bacteria.")),
        DocumentSlideSummary(40, "Micrograph: Vibrio Comma Shape", SlideCategory.CLINICAL, listOf("Curved comma-shaped Gram-negative rods typical of Vibrio cholerae.")),
        DocumentSlideSummary(41, "Micrograph: Spirilla Morphology", SlideCategory.CLINICAL, listOf("Rigid helical bacteria propelled by polar flagella.")),
        DocumentSlideSummary(42, "Micrograph: Spirochaetes Coils", SlideCategory.CLINICAL, listOf("Thin, tightly coiled flexible spiral bacteria (Treponema, Borrelia).")),
        DocumentSlideSummary(43, "Combined Bacterial Shapes Chart", SlideCategory.CLINICAL, listOf("Summary visual reference matching shape terminology to clinical genera.")),
        DocumentSlideSummary(44, "Criterion 2: Gram Staining Reaction", SlideCategory.DIAGNOSTICS, listOf("Gram-positive stain blue/violet (Staphylococci, Streptococci, C. tetani); Gram-negative stain red (Neisseria, Salmonella, Haemophilus).")),
        DocumentSlideSummary(45, "Criterion 4: Spore-Forming Ability", SlideCategory.SPORE_FORMERS, listOf("Resistant endospores formed by Bacillus and Clostridium spp.; non-spore-formers include Listeria, Streptococcus, and Escherichia.")),
        DocumentSlideSummary(46, "Criterion 5a: Oxygen Requirement", SlideCategory.CLASSIFICATION, listOf("Aerobic bacteria require oxygen (Bacillus anthracis, Corynebacteria); anaerobes grow without O2 (Clostridium spp.).")),
        DocumentSlideSummary(47, "Criterion 5b: Catalase Biochemical Test", SlideCategory.DIAGNOSTICS, listOf("Catalase enzyme breaks down H2O2 into water and O2 bubbles; differentiates Staphylococcus (+) from Streptococcus (-).")),
        DocumentSlideSummary(48, "Image: Positive Catalase Bubbles", SlideCategory.CLINICAL, listOf("Rapid oxygen effervescence upon adding 3% hydrogen peroxide to catalase-positive colonies.")),
        DocumentSlideSummary(49, "Criterion 5b: Coagulase Test", SlideCategory.DIAGNOSTICS, listOf("Converts plasma fibrinogen to fibrin clot; separates pathogenic S. aureus (+) from S. epidermidis and S. saprophyticus (-).")),
        DocumentSlideSummary(50, "Diagram: Slide & Tube Coagulase", SlideCategory.CLINICAL, listOf("Clumping on slide (bound coagulase) vs firm plasma clot in tube (free coagulase).")),
        DocumentSlideSummary(51, "Criterion 6: Flagella Possession", SlideCategory.STRUCTURE, listOf("Five arrangements: Atrichous, Monotrichous, Amphitrichous, Peritrichous, and Lophotrichous.")),
        DocumentSlideSummary(52, "Flagella Examples by Genus", SlideCategory.CLASSIFICATION, listOf("Atrichous (Lactobacilli), Monotrichous (V. cholerae), Amphitrichous (Spirillum), Peritrichous (E. coli, Salmonella), Lophotrichous (H. pylori, Pseudomonas).")),
        DocumentSlideSummary(53, "Diagram: Five Bacterial Flagella Types", SlideCategory.CLINICAL, listOf("Schematic illustration showing polar, tuft, bipolar, peritrichous, and absent flagella.")),
        DocumentSlideSummary(54, "Criterion 7: Pathogenicity", SlideCategory.CLASSIFICATION, listOf("Pathogenic (M. tuberculosis, S. pyogenes), Opportunistic (Pseudomonas aeruginosa), and Non-pathogenic (Lactobacillus spp.).")),
        DocumentSlideSummary(55, "Review Questions", SlideCategory.ASSESSMENT, listOf("Four self-assessment questions covering structure, prokaryote vs eukaryote differences, classification criteria, and flagella types."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "bstruct_prokaryote",
            module = CourseModule.BACTERIA_STRUCTURE,
            term = "Prokaryotic vs Eukaryotic Cell",
            badge = "Cell Biology",
            definition = "Prokaryotes (bacteria) lack a true nuclear membrane and membrane-bound organelles and have 70S ribosomes; eukaryotes possess a true nucleus, mitochondria, ER/Golgi, and 80S ribosomes.",
            detailsTitle = "Shared Features",
            details = listOf(
                "Both have a phospholipid bilayer plasma membrane and cytoplasm",
                "Both use DNA as genetic material and ribosomes for protein synthesis",
                "Prokaryotes divide by binary fission; eukaryotes divide via mitosis/meiosis"
            ),
            examples = listOf("Bacteria (1–10 µm)", "Fungi / Protozoa (10–100 µm)"),
            slideRef = 20
        ),
        KeyTerm(
            id = "bstruct_peptidoglycan",
            module = CourseModule.BACTERIA_STRUCTURE,
            term = "Bacterial Cell Wall & Capsule",
            badge = "Outer Layers",
            definition = "The cell wall is an outermost peptidoglycan (mucopeptide) layer conferring shape and osmotic stability, while an outer gelatinous capsule shields virulent bacteria from desiccation, immune attack, and lytic enzymes.",
            detailsTitle = "Protective Functions",
            details = listOf(
                "Peptidoglycan prevents osmotic lysis and aids cell division",
                "Capsule acts as a major virulence determinant resisting phagocytosis",
                "Cytoplasmic membrane regulates ion/nutrient transport and enzyme secretion"
            ),
            slideRef = 10
        ),
        KeyTerm(
            id = "bstruct_plasmid_nucleoid",
            module = CourseModule.BACTERIA_STRUCTURE,
            term = "Nucleoid, Plasmid & Endospore",
            badge = "Genetics & Survival",
            definition = "The nucleoid holds chromosomal DNA/RNA in the cytoplasm, plasmids are small extrachromosomal circular DNAs carrying resistance/virulence genes, and endospores preserve viability in harsh environments.",
            detailsTitle = "Key Roles",
            details = listOf(
                "Plasmids transfer antibiotic and UV resistance across bacteria",
                "Pili (fimbriae) mediate attachment and horizontal gene transfer",
                "Endospores resist heat, dehydration, and chemical disinfectants"
            ),
            examples = listOf("R-Plasmids", "70S Ribosomes", "Bacillus & Clostridium spores"),
            slideRef = 13
        ),
        KeyTerm(
            id = "bstruct_biochem_flagella",
            module = CourseModule.BACTERIA_STRUCTURE,
            term = "Catalase, Coagulase & Flagella Patterns",
            badge = "Lab Classification",
            definition = "Biochemical assays (catalase H2O2 breakdown, coagulase fibrin clotting) and flagella distribution (atrichous to peritrichous) differentiate clinically similar bacteria.",
            detailsTitle = "Diagnostic Breakdown",
            details = listOf(
                "Catalase (+): Staphylococcus vs Catalase (-): Streptococcus",
                "Coagulase (+): Staphylococcus aureus vs Coagulase (-): S. epidermidis & S. saprophyticus",
                "Flagella: Atrichous, Monotrichous, Amphitrichous, Peritrichous, Lophotrichous"
            ),
            slideRef = 47
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "bstruct_organelles",
            module = CourseModule.BACTERIA_STRUCTURE,
            title = "Bacterial Cell Structures & Functions",
            badge = "10 Organelles",
            description = "Essential anatomical components of a prokaryotic bacterial cell and their physiological roles.",
            items = listOf(
                "Cell wall (peptidoglycan): Structural shape, osmotic pressure resistance, division aid",
                "Plasma membrane: Selective transport of water/nutrients & hydrolytic enzyme secretion",
                "Nucleoid & Plasmids: Chromosomal DNA/RNA plus circular DNA for drug/UV resistance",
                "70S Ribosomes & Inclusion bodies: Protein synthesis and nutrient reserve granules",
                "Flagella, Pili & Capsule: Motility, surface adhesion/gene transfer, and immune evasion"
            ),
            slideRef = 9
        ),
        LabClassificationGroup(
            id = "bstruct_morphology",
            module = CourseModule.BACTERIA_STRUCTURE,
            title = "Classification Criteria 1–4: Shape, Stain & Spores",
            badge = "Microscopy",
            description = "Initial phenotypic identification based on shape, Gram reaction, and sporulation.",
            items = listOf(
                "Morphology: Cocci (diplococci, chains, clusters), Bacilli (chains, branching, palisades), Comma (Vibrio), Spiral (spirochaetes)",
                "Gram reaction: Blue/violet Gram-positive (Staphylococci, Streptococci, C. tetani) vs Red Gram-negative (Neisseria, Salmonella, Haemophilus)",
                "Spore formation: Endospore formers (Bacillus, Clostridium) vs non-spore formers (Listeria, Streptococcus, Escherichia)"
            ),
            slideRef = 29
        ),
        LabClassificationGroup(
            id = "bstruct_physio_flagella",
            module = CourseModule.BACTERIA_STRUCTURE,
            title = "Criteria 5–7: Oxygen, Biochemistry, Flagella & Virulence",
            badge = "Physiology",
            description = "Metabolic requirements, enzymatic reactions, motility appendages, and host impact.",
            items = listOf(
                "Oxygen: Obligate aerobes (Bacillus anthracis, Corynebacteria) vs Anaerobes (Clostridium spp.)",
                "Biochemical: Catalase (O2 bubbles from H2O2) and Coagulase (fibrin clot identifying S. aureus)",
                "Flagella: Atrichous (Lactobacilli), Monotrichous (V. cholerae), Amphitrichous (Spirillum), Peritrichous (E. coli, Salmonella), Lophotrichous (H. pylori, Pseudomonas)",
                "Pathogenicity: Pathogenic (M. tuberculosis), Opportunistic (P. aeruginosa), Non-pathogenic (Lactobacillus)"
            ),
            slideRef = 46
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "bstruct_staph_strep",
            module = CourseModule.BACTERIA_STRUCTURE,
            species = "Staphylococcus aureus vs CoNS & Streptococci",
            groupLabel = "Cocci • Catalase & Coagulase",
            stainAndMorphology = "Gram-positive (blue) spherical cocci in grape-like clusters vs chains",
            keyCharacteristics = listOf("Staphylococcus is Catalase (+); Streptococcus is Catalase (-)", "S. aureus is Coagulase (+); S. epidermidis & S. saprophyticus are Coagulase (-)"),
            diseases = listOf("Skin/soft-tissue abscesses & wound sepsis (S. aureus)", "Pharyngitis & invasive infections (S. pyogenes)"),
            specimens = listOf("Pus/wound swab", "Blood", "Throat swab"),
            diagnosticTechniques = listOf("Gram stain (purple clusters vs chains)", "Catalase test (3% H2O2 bubbles)", "Slide & Tube Coagulase test"),
            drugsOfChoice = listOf("Guided by culture & antimicrobial susceptibility (beta-lactams / vancomycin)"),
            slideRef = 47
        ),
        BacterialProfile(
            id = "bstruct_spore_aerobes",
            module = CourseModule.BACTERIA_STRUCTURE,
            species = "Bacillus anthracis & Clostridium tetani",
            groupLabel = "Spore-Forming Bacilli",
            stainAndMorphology = "Gram-positive (blue) rod-shaped bacilli producing tough heat-resistant endospores",
            keyCharacteristics = listOf("Bacillus anthracis is aerobic; Clostridium spp. are anaerobic", "Endospores resist dehydration, heat, and disinfectants"),
            diseases = listOf("Anthrax (Bacillus anthracis)", "Tetanus & anaerobic spore infections (Clostridium tetani)"),
            specimens = listOf("Lesion exudate/eschar", "Deep wound tissue", "Blood"),
            diagnosticTechniques = listOf("Gram stain & spore stain", "Aerobic vs anaerobic culture"),
            drugsOfChoice = listOf("Penicillin / Ciprofloxacin (anthrax) or Metronidazole + antitoxin (tetanus)"),
            slideRef = 45
        ),
        BacterialProfile(
            id = "bstruct_vibrio_spirillum",
            module = CourseModule.BACTERIA_STRUCTURE,
            species = "Vibrio cholerae & Spirillum / Treponema",
            groupLabel = "Curved & Spiral Morphology",
            stainAndMorphology = "Comma-shaped Gram-negative rods (V. cholerae) vs rigid/flexible coiled spiral bacteria",
            keyCharacteristics = listOf("V. cholerae has monotrichous polar flagellum", "Spirillum is amphitrichous; Spirochaetes (Treponema, Borrelia) have flexible coils"),
            diseases = listOf("Cholera watery diarrhea (V. cholerae)", "Rat-bite fever (Spirillum minus)", "Syphilis & relapsing fever (Treponema / Borrelia)"),
            specimens = listOf("Stool / rectal swab", "Blood / chancre exudate"),
            diagnosticTechniques = listOf("Gram stain (comma rods)", "Dark-field microscopy & motility", "Culture on selective media"),
            drugsOfChoice = listOf("Oral/IV rehydration + Doxycycline (cholera); Penicillin (spirochaetes)"),
            slideRef = 31
        ),
        BacterialProfile(
            id = "bstruct_flagella_refs",
            module = CourseModule.BACTERIA_STRUCTURE,
            species = "E. coli, Salmonella, H. pylori & Pseudomonas",
            groupLabel = "Flagellated & Opportunistic Rods",
            stainAndMorphology = "Gram-negative (red) bacilli distinguished by flagellar arrangement and pathogenicity",
            keyCharacteristics = listOf("Peritrichous flagella: E. coli & Salmonella", "Lophotrichous tuft flagella: Helicobacter pylori & Pseudomonas aeruginosa (opportunistic)"),
            diseases = listOf("Enteric infection & UTI (E. coli, Salmonella)", "Peptic ulcer disease (H. pylori)", "Opportunistic nosocomial infections (P. aeruginosa)"),
            specimens = listOf("Stool", "Urine", "Gastric biopsy", "Wound/sputum swab"),
            diagnosticTechniques = listOf("Gram stain (red rods)", "Motility / flagella stain", "Biochemical & culture panels"),
            drugsOfChoice = listOf("Culture-guided therapy (avoid empiric misuse due to plasmid resistance)"),
            slideRef = 52
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "bstruct_q1",
            module = CourseModule.BACTERIA_STRUCTURE,
            number = 1,
            question = "What are the structural features of bacterial cell?",
            slideRef = 55,
            keyPoints = listOf(
                "Peptidoglycan cell wall, elastic cytoplasmic lipoprotein membrane, gel-like cytoplasm, and 70S ribosomes.",
                "Nucleoid (free chromosomal DNA/RNA without nuclear membrane) and small circular plasmids carrying resistance genes.",
                "Optional accessory/protective features: gelatinous capsule, flagella (motility), pili/fimbriae (adhesion & gene transfer), inclusion bodies, and endospores."
            )
        ),
        DocumentQuestion(
            id = "bstruct_q2",
            module = CourseModule.BACTERIA_STRUCTURE,
            number = 2,
            question = "What are the differences between prokaryotic cell and eukaryotic cell?",
            slideRef = 55,
            keyPoints = listOf(
                "Nucleus & organelles: Prokaryotes lack a nuclear membrane, mitochondria, ER, and Golgi; eukaryotes have a true nucleus and membrane-bound organelles.",
                "Cell wall & size: Prokaryotic walls contain peptidoglycan (size 1–10 µm) with 70S ribosomes; eukaryotic walls (plants/fungi) have cellulose/chitin (size 10–100 µm) with 80S ribosomes.",
                "Reproduction: Prokaryotes divide asexually by binary fission; eukaryotes divide via mitosis and meiosis."
            )
        ),
        DocumentQuestion(
            id = "bstruct_q3",
            module = CourseModule.BACTERIA_STRUCTURE,
            number = 3,
            question = "What are the 5 criteria for classification of bacteria and give examples?",
            slideRef = 55,
            keyPoints = listOf(
                "1. Morphology/Shape: Cocci (Staphylococcus, Streptococci), Bacilli (Lactobacilli, C. diphtheriae), Comma (V. cholerae), Spiral (Treponema).",
                "2. Gram staining: Gram-positive blue (Staphylococci, C. tetani) vs Gram-negative red (Neisseria, Salmonella, Haemophilus).",
                "3. Spore formation: Spore formers (Bacillus, Clostridium) vs non-spore formers (Listeria, Streptococcus, Escherichia).",
                "4. Oxygen requirement & Biochemical tests: Aerobic (B. anthracis) vs Anaerobic (Clostridium); Catalase (Staphylococcus) & Coagulase (S. aureus).",
                "5. Flagella possession & Pathogenicity: Peritrichous (E. coli) vs Atrichous (Lactobacilli); Pathogenic (M. tuberculosis) vs Opportunistic (P. aeruginosa)."
            )
        ),
        DocumentQuestion(
            id = "bstruct_q4",
            module = CourseModule.BACTERIA_STRUCTURE,
            number = 4,
            question = "Mention five types of bacterial flagella",
            slideRef = 55,
            keyPoints = listOf(
                "Atrichous: No flagella at all (e.g., Lactobacilli).",
                "Monotrichous: Single flagellum at one pole (e.g., Vibrio cholerae).",
                "Amphitrichous: Single flagellum at both ends (e.g., Spirillum).",
                "Peritrichous: Multiple flagella distributed all over the cell surface (e.g., E. coli, Salmonella).",
                "Lophotrichous: A tuft of flagella located at one polar side (e.g., Helicobacter pylori, Pseudomonas spp.)."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "bstruct_quiz1",
            module = CourseModule.BACTERIA_STRUCTURE,
            question = "Which bacterial structure is composed of small circular extrachromosomal DNA carrying antibiotic and UV resistance genes?",
            options = listOf("Mesosome", "Plasmid", "70S Ribosome", "Pilus"),
            correctIndex = 1,
            explanation = "Plasmids are small, circular extrachromosomal DNA molecules inside the cytoplasm that confer resistance to antibiotics, UV light, and heavy metals.",
            slideRef = 13
        ),
        QuizItem(
            id = "bstruct_quiz2",
            module = CourseModule.BACTERIA_STRUCTURE,
            question = "Which bacterial structure specifically protects against desiccation, host immune attack, and antibacterial lytic enzymes?",
            options = listOf("Capsule", "Inclusion body", "Flagellum", "Nucleoid"),
            correctIndex = 0,
            explanation = "The gelatinous capsule protects bacteria from drying, phagocytosis/immune attack, and lytic enzymes, contributing directly to virulence.",
            slideRef = 15
        ),
        QuizItem(
            id = "bstruct_quiz3",
            module = CourseModule.BACTERIA_STRUCTURE,
            question = "Which organism exhibits angular V/L and palisade arrangements under microscopy?",
            options = listOf("Vibrio cholerae", "Corynebacterium diphtheriae", "Treponema pallidum", "Neisseria gonorrhoeae"),
            correctIndex = 1,
            explanation = "Corynebacterium diphtheriae characteristically arranges at sharp angles (palisades / Chinese-letter clusters).",
            slideRef = 30
        ),
        QuizItem(
            id = "bstruct_quiz4",
            module = CourseModule.BACTERIA_STRUCTURE,
            question = "In the diagnostic coagulase test, which organism converts fibrinogen to fibrin to form a clot?",
            options = listOf("Staphylococcus epidermidis", "Staphylococcus saprophyticus", "Staphylococcus aureus", "Streptococcus pyogenes"),
            correctIndex = 2,
            explanation = "Coagulase differentiates coagulase-positive Staphylococcus aureus from coagulase-negative S. epidermidis and S. saprophyticus.",
            slideRef = 49
        ),
        QuizItem(
            id = "bstruct_quiz5",
            module = CourseModule.BACTERIA_STRUCTURE,
            question = "What flagellar pattern features a tuft of flagella at one end of the bacterial cell (e.g., Helicobacter pylori, Pseudomonas)?",
            options = listOf("Atrichous", "Monotrichous", "Peritrichous", "Lophotrichous"),
            correctIndex = 3,
            explanation = "Lophotrichous bacteria carry a cluster/tuft of flagella at one pole, whereas peritrichous have flagella all around and amphitrichous have one at each end.",
            slideRef = 52
        )
    )
}
