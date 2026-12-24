package com.example.data

object BloodTrematodesModuleData {

    val learningObjectives = listOf(
        "Explain the medical importance and define blood trematodes (Schistosoma species).",
        "Describe general adult morphology, sexual dimorphism (dioecious worms & gynaecophoral canal), and diagnostic egg features.",
        "Trace the life cycle, freshwater snail intermediate hosts, and transmission routes of S. haematobium, S. mansoni, and S. japonicum.",
        "Identify clinical syndromes (cercarial dermatitis, Katayama syndrome, hydronephrosis), laboratory diagnostics, and Praziquantel as the drug of choice."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Blood Trematodes – Schistosomes", SlideCategory.INTRODUCTION, listOf("Lecture on blood trematodes (Schistosoma spp.) by Mr. Vianey and Dr. Anisia.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Medical importance, definition, general characteristics, and life cycles of S. haematobium, S. mansoni, and S. japonicum.")),
        DocumentSlideSummary(3, "Overview & Phylum Platyhelminthes", SlideCategory.DEFINITIONS, listOf("Schistosomes are trematodes (Platyhelminthes) that are uniquely dioecious (separate sexes) unlike hermaphroditic flukes.")),
        DocumentSlideSummary(4, "Three Primary Human Schistosomes", SlideCategory.CLASSIFICATION, listOf("S. mansoni and S. japonicum cause intestinal schistosomiasis; S. haematobium causes urinary tract schistosomiasis.")),
        DocumentSlideSummary(5, "General Adult Characteristics I", SlideCategory.STRUCTURE, listOf("Bilaterally symmetrical, cylindrical worms with oral and ventral suckers and a blind-ending gut (no anus).")),
        DocumentSlideSummary(6, "General Adult Characteristics II", SlideCategory.STRUCTURE, listOf("Adult worms measure ~10–20 mm, inhabit blood vessels, and feed on host hemoglobin globins.")),
        DocumentSlideSummary(7, "Adult Schistosome Anatomy Diagram", SlideCategory.CLINICAL, listOf("Labeled structures: oral sucker, esophagus, ventral sucker, bifurcated caeca, and reproductive organs.")),
        DocumentSlideSummary(8, "Sexual Dimorphism & Gynaecophoral Canal", SlideCategory.STRUCTURE, listOf("Male body folds ventrally into a gynaecophoral canal holding the slender female permanently in copula.")),
        DocumentSlideSummary(9, "Male Morphology & Tegument Diagram", SlideCategory.CLINICAL, listOf("Diagram highlighting the male ventral groove (gynaecophoral canal) and surface tubercles.")),
        DocumentSlideSummary(10, "Stained Adult Worms in Copula", SlideCategory.CLINICAL, listOf("Micrograph of paired adult male and female schistosomes joined inside the gynaecophoral canal.")),
        DocumentSlideSummary(11, "Schistosoma haematobium Egg Morphology", SlideCategory.DIAGNOSTICS, listOf("Pale yellow-brown, oval, 145 × 55 µm with a distinct terminal spine and fully developed miracidium.")),
        DocumentSlideSummary(12, "S. haematobium Egg Diagnostic Features", SlideCategory.DIAGNOSTICS, listOf("Terminal spine distinguishes urinary schistosomiasis eggs shed predominantly in terminal urine.")),
        DocumentSlideSummary(13, "Viable S. haematobium Egg Micrograph", SlideCategory.CLINICAL, listOf("Fresh unpreserved urine egg demonstrating flame cell movement inside the live miracidium.")),
        DocumentSlideSummary(14, "Viable vs Calcified S. haematobium Eggs", SlideCategory.CLINICAL, listOf("Calcified eggs appear smaller, black, and distorted with a less prominent terminal spine.")),
        DocumentSlideSummary(15, "Schistosoma mansoni Egg Morphology", SlideCategory.DIAGNOSTICS, listOf("Pale yellow-brown, oval, 150 × 60 µm with a prominent lateral spine and internal miracidium.")),
        DocumentSlideSummary(16, "Viable vs Non-Viable/Calcified S. mansoni Eggs", SlideCategory.CLINICAL, listOf("Non-viable eggs appear dark without flame cell movement; calcified eggs are black and distorted.")),
        DocumentSlideSummary(17, "Schistosoma japonicum Egg Morphology", SlideCategory.DIAGNOSTICS, listOf("Colourless to pale yellow-brown, round-to-oval, 90 × 65 µm with a small hook-like rudimentary lateral spine.")),
        DocumentSlideSummary(18, "S. japonicum Egg Microscopy Notes", SlideCategory.CLINICAL, listOf("Small rudimentary spine is often obscured by fecal debris or RBCs; calcified eggs appear granular.")),
        DocumentSlideSummary(19, "Comparative Wet Prep of All Three Eggs", SlideCategory.CLINICAL, listOf("Side-by-side microscopy comparing terminal spine (haematobium), lateral spine (mansoni), and rudimentary knob (japonicum).")),
        DocumentSlideSummary(20, "Mode of Transmission & Water Contamination", SlideCategory.REPLICATION, listOf("Eggs contaminate freshwater via infected urine (S. haematobium) or feces (S. mansoni, S. japonicum).")),
        DocumentSlideSummary(21, "Human Water Contact & Exposure Activities", SlideCategory.REPLICATION, listOf("Cercarial infection occurs during bathing, swimming, wading, laundry washing, drinking, or paddy/sugarcane farming.")),
        DocumentSlideSummary(22, "Freshwater Snail Intermediate Hosts", SlideCategory.CLASSIFICATION, listOf("Bulinus spp. for S. haematobium; Biomphalaria spp. for S. mansoni; Oncomelania spp. for S. japonicum.")),
        DocumentSlideSummary(23, "Snail Vector Identification Photos", SlideCategory.CLINICAL, listOf("Reference photographs of Bulinus globosus, Biomphalaria, and Oncomelania hupensis freshwater snails.")),
        DocumentSlideSummary(24, "Life Cycle Stage 1: Miracidium & Snail Penetration", SlideCategory.REPLICATION, listOf("Eggs hatch in freshwater releasing ciliated miracidia that penetrate specific snail intermediate hosts.")),
        DocumentSlideSummary(25, "Life Cycle Stage 2: Sporocysts to Cercariae", SlideCategory.REPLICATION, listOf("Two generations of sporocysts multiply inside the snail, shedding forked-tail cercariae into water.")),
        DocumentSlideSummary(26, "Life Cycle Stage 3: Skin Invasion & Schistosomulae", SlideCategory.REPLICATION, listOf("Cercariae penetrate human skin, shed their forked tails to become schistosomulae, and migrate to portal liver blood.")),
        DocumentSlideSummary(27, "Maturation & Migration to Target Veins", SlideCategory.REPLICATION, listOf("Worms mature in hepatic portal vessels, pair up, and migrate against blood flow to target venous plexuses.")),
        DocumentSlideSummary(28, "Definitive Venous Habitats by Species", SlideCategory.CLASSIFICATION, listOf("S. japonicum & S. mansoni inhabit mesenteric veins (small/large intestine); S. haematobium inhabits vesical/perivesical veins.")),
        DocumentSlideSummary(29, "Egg Migration & Shedding", SlideCategory.REPLICATION, listOf("Females deposit eggs in venules; eggs traverse tissue walls into bowel or bladder lumen for excretion.")),
        DocumentSlideSummary(30, "Animal Reservoirs of S. japonicum", SlideCategory.ZOONOTIC, listOf("Zoonotic reservoirs for S. japonicum include dogs, cats, rodents, pigs, horses, and goats.")),
        DocumentSlideSummary(31, "CDC DPDx Complete Life Cycle Diagram", SlideCategory.CLINICAL, listOf("Comprehensive 10-step life cycle chart linking human excretion, snail development, and cercarial skin penetration.")),
        DocumentSlideSummary(32, "Medical Importance: S. haematobium", SlideCategory.DISEASES, listOf("Causes urinary schistosomiasis, hematuria, bladder calcification, hydronephrosis, and Katayama syndrome.")),
        DocumentSlideSummary(33, "Medical Importance: S. mansoni & S. japonicum", SlideCategory.DISEASES, listOf("Cause cercarial dermatitis (swimmer's itch within 24h), acute Katayama syndrome, and chronic intestinal/hepatic disease.")),
        DocumentSlideSummary(34, "Diagnostic Specimens", SlideCategory.DIAGNOSTICS, listOf("Primary laboratory specimens include urine, stool, and tissue biopsy (rectal snip).")),
        DocumentSlideSummary(35, "Laboratory Diagnostic Techniques", SlideCategory.DIAGNOSTICS, listOf("Wet mount, egg concentration, polycarbonate membrane filtration, urine hatch test, Kato-Katz, biopsy histology, serology (CA), ultrasound/CT.")),
        DocumentSlideSummary(36, "Treatment: Drug of Choice", SlideCategory.TREATMENT, listOf("Praziquantel is the drug of choice for treating urinary and intestinal schistosomiasis.")),
        DocumentSlideSummary(37, "Key Points Summary I", SlideCategory.ASSESSMENT, listOf("Recap of dioecious adult morphology, snail intermediate hosts, and characteristic egg spines.")),
        DocumentSlideSummary(38, "Key Points Summary II", SlideCategory.ASSESSMENT, listOf("Recap of cercarial skin penetration, venous habitats, clinical complications, and praziquantel therapy.")),
        DocumentSlideSummary(39, "Evaluation Questions", SlideCategory.ASSESSMENT, listOf("Review questions covering the 3 medically important species, egg distinguishing features, and drug of choice.")),
        DocumentSlideSummary(40, "Five Human Schistosome Species", SlideCategory.CLASSIFICATION, listOf("Five species infecting humans: S. haematobium, S. intercalatum, S. japonicum, S. mansoni, and S. mekongi.")),
        DocumentSlideSummary(41, "Complication Spotlight: Hydronephrosis", SlideCategory.DISEASES, listOf("Swelling of the kidney caused by urine outflow obstruction from chronic S. haematobium bladder/ureter pathology.")),
        DocumentSlideSummary(42, "Syndrome Spotlight: Katayama Syndrome", SlideCategory.DISEASES, listOf("Acute febrile hypersensitivity manifestation appearing several weeks after initial schistosome infection.")),
        DocumentSlideSummary(43, "Anatomy Spotlight: Gynaecophore (Gynaecophoral Canal)", SlideCategory.STRUCTURE, listOf("Ventral groove formed by the male worm's folded margins to cradle the female throughout adult life.")),
        DocumentSlideSummary(44, "Sexual Size Dimorphism Metrics", SlideCategory.STRUCTURE, listOf("Robust tuberculate male measures 6–12 mm; slender cylindrical female measures 7–17 mm.")),
        DocumentSlideSummary(45, "Adult Worm Pair Specimen Photo", SlideCategory.CLINICAL, listOf("Detailed micrograph showing the female lying within the male gynaecophoral groove.")),
        DocumentSlideSummary(46, "Adult Male vs Female Comparison Photo", SlideCategory.CLINICAL, listOf("Visual comparison of the stout male body with oral/ventral suckers against the elongated female.")),
        DocumentSlideSummary(47, "References I", SlideCategory.ASSESSMENT, listOf("Jawetz Medical Microbiology, Brown, Levinson, and CDC DPDx parasitology resources.")),
        DocumentSlideSummary(48, "References II", SlideCategory.ASSESSMENT, listOf("Manson's Tropical Diseases, Harwood & James, and Monica Cheesbrough District Laboratory Practice.")),
        DocumentSlideSummary(49, "References III", SlideCategory.ASSESSMENT, listOf("Upton, Mike, and standard medical parasitology references."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "schisto_dioecious",
            module = CourseModule.BLOOD_TREMATODES,
            term = "Dioecious Adults & Gynaecophoral Canal",
            badge = "Morphology",
            definition = "Unlike other trematodes that are hermaphroditic, Schistosoma species have separate sexes (dioecious); the robust male (6–12 mm) folds ventrally to form the gynaecophoral canal cradling the slender female (7–17 mm) permanently in copula.",
            detailsTitle = "Structural Hallmarks",
            details = listOf(
                "Bilateral symmetry, cylindrical body with oral and ventral suckers",
                "Blind-ending alimentary tract (mouth, esophagus, bifurcated caeca; no anus)",
                "Feed on host hemoglobin globins inside venous plexuses"
            ),
            slideRef = 8
        ),
        KeyTerm(
            id = "schisto_egg_spines",
            module = CourseModule.BLOOD_TREMATODES,
            term = "Diagnostic Egg Spines & Flame Cell Movement",
            badge = "Microscopy",
            definition = "Species identification relies on egg size and spine position; viable fresh eggs contain a live miracidium displaying flame cell ciliary movement, whereas calcified eggs turn black and distorted.",
            detailsTitle = "Egg Comparison",
            details = listOf(
                "S. haematobium: 145 × 55 µm, oval, terminal spine (urine)",
                "S. mansoni: 150 × 60 µm, oval, prominent lateral spine (stool)",
                "S. japonicum: 90 × 65 µm, round-to-oval, small hook-like rudimentary spine (stool)"
            ),
            slideRef = 11
        ),
        KeyTerm(
            id = "schisto_life_cycle",
            module = CourseModule.BLOOD_TREMATODES,
            term = "Miracidia, Sporocysts, Forked-Tail Cercariae & Schistosomulae",
            badge = "Life Cycle",
            definition = "Eggs hatch in freshwater into ciliated miracidia that infect specific snails, undergo two sporocyst generations, and release forked-tail cercariae that penetrate human skin and transform into schistosomulae.",
            detailsTitle = "Snail Intermediate Hosts",
            details = listOf(
                "Bulinus spp. (e.g., B. globosus) -> S. haematobium",
                "Biomphalaria spp. -> S. mansoni",
                "Oncomelania spp. (e.g., O. hupensis) -> S. japonicum"
            ),
            examples = listOf("Miracidium", "Sporocyst", "Cercaria", "Schistosomula"),
            slideRef = 24
        ),
        KeyTerm(
            id = "schisto_syndromes",
            module = CourseModule.BLOOD_TREMATODES,
            term = "Cercarial Dermatitis, Katayama Syndrome & Praziquantel",
            badge = "Clinical & Therapy",
            definition = "Skin invasion causes cercarial dermatitis (swimmer's itch within 24h), acute systemic immune reaction produces Katayama syndrome weeks later, and Praziquantel is the drug of choice for all species.",
            detailsTitle = "Chronic Sequelae",
            details = listOf(
                "Hydronephrosis and bladder calcification in urinary schistosomiasis",
                "Intestinal wall inflammation and hepatosplenic fibrosis in S. mansoni / S. japonicum",
                "Praziquantel treats all human schistosome infections"
            ),
            slideRef = 32
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "schisto_species_habitats",
            module = CourseModule.BLOOD_TREMATODES,
            title = "Human Schistosome Species & Definitive Venous Habitats",
            badge = "5 Human Species",
            description = "Three major species dominate clinical disease alongside two regional human species (S. intercalatum and S. mekongi).",
            items = listOf(
                "S. haematobium: Vesical & perivesical venous plexus of bladder (and rectal venules) -> urinary schistosomiasis",
                "S. mansoni: Mesenteric veins draining the large intestine (and superior mesenteric branches) -> intestinal schistosomiasis",
                "S. japonicum: Superior mesenteric veins draining the small intestine -> zoonotic intestinal schistosomiasis",
                "Other human species (Slide 40): S. intercalatum and S. mekongi"
            ),
            slideRef = 28
        ),
        LabClassificationGroup(
            id = "schisto_snails_transmission",
            module = CourseModule.BLOOD_TREMATODES,
            title = "Freshwater Snail Hosts & Water-Contact Transmission",
            badge = "Epidemiology",
            description = "Transmission requires fecal or urinary water contamination, specific freshwater snail hosts, and human skin exposure to cercariae.",
            items = listOf(
                "Bulinus (e.g., B. globosus): Intermediate host for S. haematobium",
                "Biomphalaria: Intermediate host for S. mansoni",
                "Oncomelania (e.g., O. hupensis): Intermediate host for S. japonicum (plus animal reservoirs: dogs, cats, rodents, pigs, horses, goats)",
                "Risk activities: Bathing, swimming, wading, washing clothes, drinking contaminated water, paddy/sugarcane farming"
            ),
            slideRef = 22
        ),
        LabClassificationGroup(
            id = "schisto_lab_diagnostics",
            module = CourseModule.BLOOD_TREMATODES,
            title = "Specimens & Laboratory Diagnostic Techniques",
            badge = "Diagnostics",
            description = "Direct parasitological egg detection supplemented by concentration, biopsy, serology, and imaging.",
            items = listOf(
                "Specimens: Urine (S. haematobium), Stool (S. mansoni, S. japonicum), and Rectal snip biopsy",
                "Direct & Quantitative Microscopy: Wet preparation of stool, egg concentration method, Kato-Katz technique, polycarbonate membrane filtration, and urine hatch test",
                "Tissue, Serology & Imaging: Histological examination of biopsy, serological tests (CA), Ultrasound, and CT scan"
            ),
            slideRef = 35
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "schisto_haematobium",
            module = CourseModule.BLOOD_TREMATODES,
            species = "Schistosoma haematobium",
            groupLabel = "Urinary Blood Fluke • Terminal Spine",
            stainAndMorphology = "Pale yellow-brown oval egg (145 × 55 µm) with a characteristic terminal spine; viable urine eggs show flame cell movement",
            keyCharacteristics = listOf(
                "Intermediate host: Bulinus freshwater snail (e.g., B. globosus)",
                "Adult habitat: Vesical & perivesical venous plexus of bladder",
                "Calcified eggs appear smaller, black, and distorted"
            ),
            diseases = listOf(
                "Urinary schistosomiasis (hematuria)",
                "Bladder calcification & hydronephrosis",
                "Cercarial dermatitis & Katayama syndrome"
            ),
            specimens = listOf("Urine", "Bladder/rectal biopsy"),
            diagnosticTechniques = listOf(
                "Polycarbonate membrane filtration of urine",
                "Urine hatch test for live miracidia",
                "Microscopy for terminal-spined eggs & ultrasound/CT"
            ),
            drugsOfChoice = listOf("Praziquantel"),
            slideRef = 11
        ),
        BacterialProfile(
            id = "schisto_mansoni",
            module = CourseModule.BLOOD_TREMATODES,
            species = "Schistosoma mansoni",
            groupLabel = "Intestinal Blood Fluke • Lateral Spine",
            stainAndMorphology = "Pale yellow-brown oval egg (150 × 60 µm) featuring a prominent lateral spine and developed miracidium",
            keyCharacteristics = listOf(
                "Intermediate host: Biomphalaria freshwater snail",
                "Adult habitat: Mesenteric veins draining the large intestine",
                "Non-viable eggs appear dark with no structural detail or flame cell motion"
            ),
            diseases = listOf(
                "Intestinal & hepatosplenic schistosomiasis",
                "Cercarial dermatitis (within 24h)",
                "Katayama syndrome (acute phase)"
            ),
            specimens = listOf("Stool", "Rectal snip biopsy"),
            diagnosticTechniques = listOf(
                "Kato-Katz thick smear & stool wet preparation",
                "Egg concentration & rectal biopsy histology",
                "Serological tests (CA) & ultrasound/CT"
            ),
            drugsOfChoice = listOf("Praziquantel"),
            slideRef = 15
        ),
        BacterialProfile(
            id = "schisto_japonicum",
            module = CourseModule.BLOOD_TREMATODES,
            species = "Schistosoma japonicum",
            groupLabel = "Intestinal Blood Fluke • Rudimentary Spine",
            stainAndMorphology = "Colourless to pale yellow-brown round-to-oval egg (90 × 65 µm) with a small hook-like rudimentary spine",
            keyCharacteristics = listOf(
                "Intermediate host: Oncomelania snail (e.g., O. hupensis)",
                "Adult habitat: Superior mesenteric veins draining small intestine",
                "Zoonotic reservoirs: dogs, cats, rodents, pigs, horses, goats"
            ),
            diseases = listOf(
                "Severe intestinal & hepatosplenic schistosomiasis",
                "Cercarial dermatitis (swimmer's itch)",
                "Katayama syndrome"
            ),
            specimens = listOf("Stool", "Rectal snip biopsy"),
            diagnosticTechniques = listOf(
                "Stool concentration & Kato-Katz (rudimentary spine often masked by debris/RBCs)",
                "Histological biopsy examination",
                "Serology (CA), ultrasound & CT scan"
            ),
            drugsOfChoice = listOf("Praziquantel"),
            slideRef = 17
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "schisto_q1",
            module = CourseModule.BLOOD_TREMATODES,
            number = 1,
            question = "What are the three species of Schistosomes of medical importance?",
            slideRef = 39,
            keyPoints = listOf(
                "Schistosoma haematobium — causes urinary tract schistosomiasis (vesical/perivesical venous plexus).",
                "Schistosoma mansoni — causes intestinal schistosomiasis (mesenteric veins draining large intestine).",
                "Schistosoma japonicum — causes intestinal schistosomiasis (superior mesenteric veins; zoonotic reservoirs include dogs, cats, pigs, rodents)."
            )
        ),
        DocumentQuestion(
            id = "schisto_q2",
            module = CourseModule.BLOOD_TREMATODES,
            number = 2,
            question = "What are the distinguishing features of eggs of schistosomes?",
            slideRef = 39,
            keyPoints = listOf(
                "S. haematobium: Pale yellow-brown, oval, 145 × 55 µm, terminal spine, shed in urine; viable eggs show flame cell movement.",
                "S. mansoni: Pale yellow-brown, oval, 150 × 60 µm, prominent lateral spine, shed in stool.",
                "S. japonicum: Colourless to pale yellow-brown, round-to-oval, smaller (90 × 65 µm), small hook-like rudimentary spine often obscured by fecal debris or RBCs."
            )
        ),
        DocumentQuestion(
            id = "schisto_q3",
            module = CourseModule.BLOOD_TREMATODES,
            number = 3,
            question = "What is the drug of choice for schistosomiasis?",
            slideRef = 39,
            keyPoints = listOf(
                "Praziquantel is the drug of choice for treating urinary and intestinal schistosomiasis across all medically important Schistosoma species."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "schisto_quiz1",
            module = CourseModule.BLOOD_TREMATODES,
            question = "How do adult Schistosoma worms differ from most other trematodes (flukes)?",
            options = listOf(
                "They have a segmented ribbon body with a scolex",
                "They are dioecious (separate sexes) with the female held in the male's gynaecophoral canal",
                "They possess a complete digestive tract ending in an anus",
                "They lack oral and ventral suckers"
            ),
            correctIndex = 1,
            explanation = "Unlike other trematodes that are hermaphroditic, schistosomes are dioecious; the male forms a ventral gynaecophoral canal to hold the slender female in copula.",
            slideRef = 8
        ),
        QuizItem(
            id = "schisto_quiz2",
            module = CourseModule.BLOOD_TREMATODES,
            question = "An oval egg measuring ~145 × 55 µm with a terminal spine and active flame cell movement in fresh urine identifies:",
            options = listOf(
                "Schistosoma mansoni",
                "Schistosoma japonicum",
                "Schistosoma haematobium",
                "Fasciola hepatica"
            ),
            correctIndex = 2,
            explanation = "S. haematobium produces oval eggs (~145 × 55 µm) with a characteristic terminal spine that are excreted primarily in urine.",
            slideRef = 11
        ),
        QuizItem(
            id = "schisto_quiz3",
            module = CourseModule.BLOOD_TREMATODES,
            question = "Which freshwater snail genus acts as the intermediate host for Schistosoma mansoni?",
            options = listOf("Bulinus", "Biomphalaria", "Oncomelania", "Anopheles"),
            correctIndex = 1,
            explanation = "Biomphalaria snails serve as intermediate hosts for S. mansoni, whereas Bulinus transmits S. haematobium and Oncomelania transmits S. japonicum.",
            slideRef = 22
        ),
        QuizItem(
            id = "schisto_quiz4",
            module = CourseModule.BLOOD_TREMATODES,
            question = "Which larval stage is released from infected snails and penetrates intact human skin during water contact?",
            options = listOf("Miracidium", "Sporocyst", "Forked-tail cercaria", "Rhabditiform larva"),
            correctIndex = 2,
            explanation = "Forked-tail cercariae emerge from snails, penetrate human skin, shed their forked tails to become schistosomulae, and migrate to the portal liver blood.",
            slideRef = 26
        ),
        QuizItem(
            id = "schisto_quiz5",
            module = CourseModule.BLOOD_TREMATODES,
            question = "What is the drug of choice for treating infections caused by S. haematobium, S. mansoni, and S. japonicum?",
            options = listOf("Metronidazole", "Praziquantel", "Albendazole", "Ivermectin"),
            correctIndex = 1,
            explanation = "Praziquantel is the drug of choice for urinary and intestinal schistosomiasis.",
            slideRef = 36
        )
    )
}
