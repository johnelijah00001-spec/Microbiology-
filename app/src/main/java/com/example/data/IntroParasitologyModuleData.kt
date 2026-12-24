package com.example.data

object IntroParasitologyModuleData {

    val learningObjectives = listOf(
        "Define parasitology, parasite, endoparasite, ectoparasite, host, parasitism, and zoonosis.",
        "Differentiate symbiotic associations: mutualism, commensalism, phoresis, and parasitism.",
        "Classify hosts (definitive, intermediate, natural, reservoir, accidental, transport) and vectors (mechanical vs biological).",
        "Classify medically important parasites into Helminthes (Cestodes, Trematodes, Nematodes), Protozoa, and Medical Entomology."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Concepts of Parasites in Detecting Cause of Diseases", SlideCategory.INTRODUCTION, listOf("Introduction to Parasitology 1, presented by Mr. Vianey and Dr. Anisia.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Definitions, parasitism, host categories, parasite taxonomy, life cycles, sites of infestation, and target organs.")),
        DocumentSlideSummary(3, "Eight Core Study Areas per Parasite", SlideCategory.INTRODUCTION, listOf("Geographic distribution, morphology/stages, life cycle, transmission, pathology, diagnosis, treatment, and prevention/control.")),
        DocumentSlideSummary(4, "Definitions: Parasitology, Parasite & Pathogen", SlideCategory.DEFINITIONS, listOf("Parasitology studies parasites; a parasite lives on/in another species deriving food, shelter, and protection.")),
        DocumentSlideSummary(5, "Definitions: Parasitism, Zoonosis & Host", SlideCategory.DEFINITIONS, listOf("Parasitism harms the host while benefiting the parasite; zoonosis spreads between vertebrate animals and humans.")),
        DocumentSlideSummary(6, "Symbiosis & Biological Relationships", SlideCategory.DEFINITIONS, listOf("Mutualism (both benefit), Commensalism (one benefits, other unaffected), and Phoresis (mechanical carriage without feeding).")),
        DocumentSlideSummary(7, "Visual Examples: Mutualism & Phoresis", SlideCategory.CLINICAL, listOf("Gut bacteria mutualism vs sedentary protozoans carried mechanically on aquatic turtle shells.")),
        DocumentSlideSummary(8, "Visual Examples: Commensalism", SlideCategory.CLINICAL, listOf("Birds nesting in a tree and non-pathogenic Entamoeba coli residing harmlessly in the human gut.")),
        DocumentSlideSummary(9, "Examples of Medically Important Parasites", SlideCategory.CLASSIFICATION, listOf("Plasmodium, Entamoeba histolytica, Ascaris lumbricoides, hookworms (N. americanus, A. duodenale), Balantidium coli, Schistosoma mansoni.")),
        DocumentSlideSummary(10, "Endoparasites vs Ectoparasites", SlideCategory.CLASSIFICATION, listOf("Endoparasites live inside the body causing infection (Ascaris, Plasmodium); ectoparasites live outside causing infestation (lice, ticks).")),
        DocumentSlideSummary(11, "Clinical Examples: Lice & Ticks", SlideCategory.CLINICAL, listOf("Ectoparasites including Pediculus humanus corporis, head lice (P. capitis), pubic lice (Pthirus pubis), and ticks.")),
        DocumentSlideSummary(12, "Obligatory vs Facultative Parasites", SlideCategory.CLASSIFICATION, listOf("Obligatory parasites cannot live without a host (Plasmodium falciparum); facultative parasites adapt from free-living to parasitic (Strongyloides stercoralis).")),
        DocumentSlideSummary(13, "Accidental & Opportunistic Parasites", SlideCategory.CLASSIFICATION, listOf("Accidental parasites infect unusual hosts (Toxocara canis causing visceral larva migrans); opportunistic ones exploit immunosuppression (Toxoplasma gondii).")),
        DocumentSlideSummary(14, "Larval & Zoonotic Parasites", SlideCategory.CLASSIFICATION, listOf("Larval parasites cause pathology in the larval stage (Echinococcus granulosus); zoonotic parasites cross from animals to humans (Trichinella spiralis).")),
        DocumentSlideSummary(15, "Definitive vs Intermediate Hosts", SlideCategory.REPLICATION, listOf("Definitive/primary host harbors adult sexual stages (man for S. haematobium); intermediate/secondary host harbors larval/asexual stages (Bulinus snail).")),
        DocumentSlideSummary(16, "Natural, Reservoir, Accidental & Transport Hosts", SlideCategory.REPLICATION, listOf("Mosquito natural host (Plasmodium), dog reservoir (Leishmania donovani), accidental human host & rodent transport host (Toxocara canis).")),
        DocumentSlideSummary(17, "Mechanical vs Biological Vectors", SlideCategory.REPLICATION, listOf("Mechanical vectors carry parasites unchanged (housefly with E. histolytica cysts); biological vectors support pathogen development (Anopheles mosquito).")),
        DocumentSlideSummary(18, "Diagram: Mechanical Vector Transmission", SlideCategory.CLINICAL, listOf("Housefly (Musca domestica) transferring cysts from contaminated feces to human food.")),
        DocumentSlideSummary(19, "Diagram: Biological Vector Transmission", SlideCategory.CLINICAL, listOf("Anopheles female mosquito transmitting Plasmodium malaria sporozoites during blood feeding.")),
        DocumentSlideSummary(20, "Classification of Parasites: Three Groups", SlideCategory.CLASSIFICATION, listOf("Divided into Helminthes (Platyhelminthes & Nemathelminthes), Protozoa, and Medical Entomology.")),
        DocumentSlideSummary(21, "Helminthes: Cestoda (Tapeworms)", SlideCategory.CLASSIFICATION, listOf("Ribbon-like segmented flatworms: Taenia solium (pork), T. saginata (beef), H. nana (dwarf), D. latum (fish), Echinococcus & Dipylidium (dog).")),
        DocumentSlideSummary(22, "Helminthes: Trematoda (Flukes)", SlideCategory.CLASSIFICATION, listOf("Leaf-shaped flatworms grouped by habitat: Blood (Schistosoma), Lung (Paragonimus), Liver (Clonorchis, Fasciola), Intestinal (Fasciolopsis).")),
        DocumentSlideSummary(23, "Helminthes: Nematoda (Roundworms)", SlideCategory.CLASSIFICATION, listOf("Unsegmented cylindrical worms with separate sexes: Intestinal (Ascaris, Trichuris, Enterobius, Strongyloides) and Tissue (Loa loa, Wuchereria, Onchocerca, Trichinella).")),
        DocumentSlideSummary(24, "Protozoa Classification by Site I", SlideCategory.CLASSIFICATION, listOf("Blood protozoa (Plasmodium, Trypanosoma, Leishmania, Babesia) and Intestinal protozoa (Entamoeba, Giardia, Cryptosporidium, Balantidium).")),
        DocumentSlideSummary(25, "Protozoa Classification by Site II", SlideCategory.CLASSIFICATION, listOf("Urogenital (Trichomonas vaginalis) and Tissue/Free-living CNS protozoa (Toxoplasma, Acanthamoeba, Naegleria).")),
        DocumentSlideSummary(26, "Medical Entomology Vectors I", SlideCategory.ZOONOTIC, listOf("Mosquitoes, Tsetse flies, Black flies, Houseflies, and Fleas acting as disease vectors or pests.")),
        DocumentSlideSummary(27, "Medical Entomology Vectors II", SlideCategory.ZOONOTIC, listOf("Ticks, Cockroaches, Lice, and Mites causing direct infestation or transmitting pathogens.")),
        DocumentSlideSummary(28, "Why Are There So Many Parasite Species?", SlideCategory.INTRODUCTION, listOf("Discussion prompt exploring host diversity, co-evolution, and niche specialization across animal kingdoms.")),
        DocumentSlideSummary(29, "Reference Textbooks", SlideCategory.ASSESSMENT, listOf("Manson's Tropical Diseases, Parija, Burton, Jeffrey & Leach, Monica Cheesbrough Vol. 1 & 2, and Bogitsh & Cheng.")),
        DocumentSlideSummary(30, "Closing Note", SlideCategory.ASSESSMENT, listOf("Concluding encouragement to connect parasite morphology and life cycles to accurate clinical diagnosis."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "para_symbiosis",
            module = CourseModule.INTRO_PARASITOLOGY,
            term = "Symbiosis: Mutualism, Commensalism, Phoresis & Parasitism",
            badge = "Relationships",
            definition = "Biological associations span mutualism (both benefit), commensalism (one benefits neutrally), phoresis (mechanical transport without feeding), and parasitism (one benefits while harming the host).",
            detailsTitle = "Course Examples",
            details = listOf(
                "Mutualism: Normal gut flora bacteria aiding host digestion/vitamins",
                "Commensalism: Entamoeba coli in human intestine without causing disease",
                "Phoresis: Sedentary protozoans hitchhiking on aquatic turtle shells",
                "Parasitism: Plasmodium spp., hookworms, and ticks harming their hosts"
            ),
            slideRef = 6
        ),
        KeyTerm(
            id = "para_types",
            module = CourseModule.INTRO_PARASITOLOGY,
            term = "Endoparasite vs Ectoparasite & Survival Modes",
            badge = "Parasite Types",
            definition = "Endoparasites invade internal organs causing infection (e.g., Ascaris, Plasmodium), whereas ectoparasites attach externally causing infestation (e.g., Pediculus lice, ticks).",
            detailsTitle = "Life Strategy Classes",
            details = listOf(
                "Obligatory: Strictly host-dependent (Plasmodium falciparum)",
                "Facultative: Can alternate between free-living soil and host (Strongyloides stercoralis)",
                "Accidental / Opportunistic: Unusual host (Toxocara canis) or immunocompromised host (Toxoplasma gondii)",
                "Larval / Zoonotic: Larval pathology (Echinococcus) or animal-to-human spread (Trichinella spiralis)"
            ),
            slideRef = 10
        ),
        KeyTerm(
            id = "para_hosts",
            module = CourseModule.INTRO_PARASITOLOGY,
            term = "Definitive, Intermediate, Reservoir & Transport Hosts",
            badge = "Host Roles",
            definition = "A definitive (primary) host harbors the mature sexual parasite, while an intermediate (secondary) host supports immature/asexual larval development.",
            detailsTitle = "Epidemiological Examples",
            details = listOf(
                "Definitive host: Human harboring adult Schistosoma haematobium",
                "Intermediate host: Bulinus freshwater snail for S. haematobium",
                "Reservoir host: Domestic dogs maintaining Leishmania donovani",
                "Transport & Accidental host: Rodents carrying Toxocara canis without development; humans accidentally infected"
            ),
            slideRef = 15
        ),
        KeyTerm(
            id = "para_vectors",
            module = CourseModule.INTRO_PARASITOLOGY,
            term = "Mechanical vs Biological Vectors",
            badge = "Transmission",
            definition = "Mechanical vectors physically carry infective stages without internal parasite development, whereas biological vectors are essential hosts in which the parasite multiplies or develops.",
            detailsTitle = "Classic Vector Pairs",
            details = listOf(
                "Mechanical vector: Housefly (Musca domestica) carrying Entamoeba histolytica cysts onto food",
                "Biological vector: Female Anopheles mosquito supporting Plasmodium sexual cycle"
            ),
            examples = listOf("Musca domestica", "Anopheles", "Tsetse fly", "Black fly"),
            slideRef = 17
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "para_cestodes_trematodes",
            module = CourseModule.INTRO_PARASITOLOGY,
            title = "Platyhelminthes: Cestodes (Tapeworms) & Trematodes (Flukes)",
            badge = "Flatworms",
            description = "Segmented ribbon-like tapeworms and unsegmented leaf-shaped flukes classified by host and anatomical site.",
            items = listOf(
                "Cestoda (Tapeworms): Taenia solium (pork), Taenia saginata (beef), Hymenolepis nana (dwarf), Diphyllobothrium latum (fish), Echinococcus granulosus & Dipylidium caninum (dog)",
                "Blood Flukes: Schistosoma spp. (S. mansoni, S. haematobium)",
                "Lung Flukes: Paragonimus spp.",
                "Liver Flukes: Clonorchis sinensis, Fasciola hepatica, Opisthorchis spp.",
                "Intestinal Flukes: Fasciolopsis buski, Heterophyes, Metagonimus, Echinostoma spp."
            ),
            slideRef = 21
        ),
        LabClassificationGroup(
            id = "para_nematodes",
            module = CourseModule.INTRO_PARASITOLOGY,
            title = "Nemathelminthes: Intestinal & Tissue Nematodes",
            badge = "Roundworms",
            description = "Cylindrical, unsegmented worms with separate sexes, body cavities, and complete organ systems.",
            items = listOf(
                "Intestinal nematodes: Ascaris lumbricoides, Trichuris trichiura (whipworm), Enterobius vermicularis (pin/threadworm), Strongyloides stercoralis, Ancylostoma duodenale & Necator americanus",
                "Tissue nematodes: Loa loa, Wuchereria bancrofti, Onchocerca volvulus, Brugia spp., and Trichinella spiralis"
            ),
            slideRef = 23
        ),
        LabClassificationGroup(
            id = "para_protozoa_entomology",
            module = CourseModule.INTRO_PARASITOLOGY,
            title = "Protozoa (by Niche) & Medical Entomology",
            badge = "Unicellular & Arthropods",
            description = "Single-celled eukaryotic parasites categorized by target body compartment alongside medically important arthropod vectors.",
            items = listOf(
                "Blood Protozoa: Plasmodium, Trypanosoma, Leishmania, Babesia",
                "Intestinal & Urogenital Protozoa: Entamoeba histolytica, Giardia, Cryptosporidium, Balantidium coli; Trichomonas vaginalis",
                "Tissue Protozoa: Toxoplasma gondii, Acanthamoeba, Naegleria",
                "Medical Entomology: Mosquitoes, Tsetse flies, Black flies, Houseflies, Fleas, Ticks, Cockroaches, Lice (Pediculus/Pthirus), Mites"
            ),
            slideRef = 24
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "para_plasmodium",
            module = CourseModule.INTRO_PARASITOLOGY,
            species = "Plasmodium spp. (e.g., P. falciparum)",
            groupLabel = "Blood Protozoan • Obligatory",
            stainAndMorphology = "Intracellular obligatory endoparasitic blood protozoan; requires Anopheles biological vector",
            keyCharacteristics = listOf("Definitive/natural vector is female Anopheles mosquito", "Cannot survive independently outside its hosts"),
            diseases = listOf("Malaria (febrile paroxysms, anemia, severe cerebral malaria)"),
            specimens = listOf("Peripheral blood smear (thick & thin films)"),
            diagnosticTechniques = listOf("Giemsa-stained blood microscopy", "Malaria Rapid Diagnostic Tests (RDTs)"),
            drugsOfChoice = listOf("Artemisinin-based combination therapy (ACT) & vector control"),
            slideRef = 12
        ),
        BacterialProfile(
            id = "para_schistosoma",
            module = CourseModule.INTRO_PARASITOLOGY,
            species = "Schistosoma haematobium & S. mansoni",
            groupLabel = "Blood Trematode (Fluke)",
            stainAndMorphology = "Leaf-shaped dioecious blood trematode; humans act as definitive host",
            keyCharacteristics = listOf("Bulinus snail acts as intermediate host for S. haematobium", "Endoparasite transmitted via cercarial skin penetration in freshwater"),
            diseases = listOf("Urinary schistosomiasis (S. haematobium)", "Intestinal/hepatic schistosomiasis (S. mansoni)"),
            specimens = listOf("Urine (terminal stream for S. haematobium)", "Stool (for S. mansoni)"),
            diagnosticTechniques = listOf("Microscopic egg detection (terminal vs lateral spine)", "Urine filtration / Kato-Katz"),
            drugsOfChoice = listOf("Praziquantel + snail control & safe water sanitation"),
            slideRef = 15
        ),
        BacterialProfile(
            id = "para_entamoeba_giardia",
            module = CourseModule.INTRO_PARASITOLOGY,
            species = "Entamoeba histolytica vs E. coli & Giardia",
            groupLabel = "Intestinal Protozoa",
            stainAndMorphology = "Enteric protozoan trophozoites and environmentally resistant cysts",
            keyCharacteristics = listOf("E. coli is a harmless gut commensal; E. histolytica is pathogenic", "Houseflies (Musca domestica) act as mechanical vectors transferring cysts to food"),
            diseases = listOf("Amoebic dysentery & liver abscess (E. histolytica)", "Giardiasis malabsorptive diarrhea"),
            specimens = listOf("Fresh stool specimen"),
            diagnosticTechniques = listOf("Saline & iodine wet mount microscopy for cysts/trophozoites", "Stool antigen / PCR"),
            drugsOfChoice = listOf("Metronidazole (plus luminal agent for E. histolytica) & food hygiene"),
            slideRef = 17
        ),
        BacterialProfile(
            id = "para_taenia_echino",
            module = CourseModule.INTRO_PARASITOLOGY,
            species = "Taenia solium, T. saginata & Echinococcus granulosus",
            groupLabel = "Cestodes (Tapeworms)",
            stainAndMorphology = "Band-like segmented flatworms; E. granulosus causes pathology predominantly in larval stage",
            keyCharacteristics = listOf("T. solium (pork), T. saginata (beef), E. granulosus & Dipylidium caninum (dog)", "Echinococcus acts as a classic larval parasite forming hydatid cysts"),
            diseases = listOf("Taeniasis & neurocysticercosis (T. solium)", "Hydatid cyst disease (Echinococcus granulosus)"),
            specimens = listOf("Stool (proglottids/eggs)", "Serum & cyst imaging/aspirate"),
            diagnosticTechniques = listOf("Stool microscopy for eggs/proglottids", "Serology & ultrasound/CT for hydatid cysts"),
            drugsOfChoice = listOf("Praziquantel / Albendazole & thorough meat cooking"),
            slideRef = 21
        ),
        BacterialProfile(
            id = "para_ascaris_strongyloides",
            module = CourseModule.INTRO_PARASITOLOGY,
            species = "Ascaris lumbricoides & Strongyloides stercoralis",
            groupLabel = "Intestinal Nematodes",
            stainAndMorphology = "Unsegmented roundworms with separate sexes and complete digestive/reproductive systems",
            keyCharacteristics = listOf("Strongyloides stercoralis is a facultative parasite capable of free-living soil cycles", "Toxocara canis is an accidental human parasite carried by rodent transport hosts"),
            diseases = listOf("Ascariasis intestinal obstruction", "Strongyloidiasis", "Visceral larva migrans (T. canis)"),
            specimens = listOf("Stool", "Sputum/BAL (larval migration)"),
            diagnosticTechniques = listOf("Stool concentration microscopy for eggs/larvae"),
            drugsOfChoice = listOf("Albendazole or Mebendazole (Ivermectin for Strongyloides)"),
            slideRef = 23
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "para_q1",
            module = CourseModule.INTRO_PARASITOLOGY,
            number = 1,
            question = "Distinguish between Mutualism, Commensalism, Phoresis, and Parasitism with examples.",
            slideRef = 6,
            keyPoints = listOf(
                "Mutualism: Both organisms benefit (e.g., normal gut bacteria producing vitamins).",
                "Commensalism: One benefits while the host is unharmed/unaffected (e.g., Entamoeba coli in the human colon).",
                "Phoresis: One organism is mechanically carried without metabolic or food dependency (e.g., protozoans on turtle shells).",
                "Parasitism: Parasite benefits at the expense and harm of the host (e.g., Plasmodium, ticks, Ascaris)."
            )
        ),
        DocumentQuestion(
            id = "para_q2",
            module = CourseModule.INTRO_PARASITOLOGY,
            number = 2,
            question = "Contrast Endoparasites vs Ectoparasites and Obligatory vs Facultative parasites.",
            slideRef = 10,
            keyPoints = listOf(
                "Endoparasites live inside host tissues/cavities causing infection (Ascaris, hookworms, Plasmodium); Ectoparasites live on the external surface causing infestation (Pediculus lice, ticks).",
                "Obligatory parasites cannot complete their life cycle without a host (Plasmodium falciparum); Facultative parasites can switch between free-living and parasitic existence (Strongyloides stercoralis)."
            )
        ),
        DocumentQuestion(
            id = "para_q3",
            module = CourseModule.INTRO_PARASITOLOGY,
            number = 3,
            question = "Differentiate Definitive, Intermediate, Reservoir, and Transport hosts, plus Mechanical vs Biological vectors.",
            slideRef = 15,
            keyPoints = listOf(
                "Definitive host harbors the adult sexual stage (human for S. haematobium); Intermediate host harbors the larval/asexual stage (Bulinus snail).",
                "Reservoir host maintains infection in nature (dog for Leishmania donovani); Transport host carries stages without reproduction (rodents for Toxocara canis).",
                "Mechanical vector carries stages passively (housefly with E. histolytica cysts); Biological vector supports parasite development/multiplication (Anopheles for Plasmodium)."
            )
        ),
        DocumentQuestion(
            id = "para_q4",
            module = CourseModule.INTRO_PARASITOLOGY,
            number = 4,
            question = "Outline the three major groups of parasites of medical importance and list examples in each.",
            slideRef = 20,
            keyPoints = listOf(
                "1. Helminthes: Platyhelminthes — Cestodes (Taenia solium, T. saginata, Echinococcus) & Trematodes (Schistosoma, Fasciola, Paragonimus); Nemathelminthes — Intestinal (Ascaris, Trichuris, Enterobius) & Tissue nematodes (Wuchereria, Loa loa, Onchocerca).",
                "2. Protozoa: Blood (Plasmodium, Trypanosoma, Leishmania), Intestinal (E. histolytica, Giardia, Cryptosporidium), Urogenital (T. vaginalis), Tissue (Toxoplasma, Naegleria).",
                "3. Medical Entomology: Mosquitoes, tsetse flies, black flies, houseflies, fleas, ticks, cockroaches, lice, and mites."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "para_quiz1",
            module = CourseModule.INTRO_PARASITOLOGY,
            question = "Which biological relationship involves one organism being mechanically carried by another without depending on it for food?",
            options = listOf("Mutualism", "Commensalism", "Phoresis", "Parasitism"),
            correctIndex = 2,
            explanation = "In phoresis, the smaller organism (phoront) is mechanically transported by the host without feeding on it (e.g., sedentary protozoans on aquatic turtles).",
            slideRef = 6
        ),
        QuizItem(
            id = "para_quiz2",
            module = CourseModule.INTRO_PARASITOLOGY,
            question = "In the life cycle of Schistosoma haematobium, what role does the freshwater Bulinus snail play?",
            options = listOf(
                "Definitive (primary) host",
                "Intermediate (secondary) host",
                "Mechanical vector",
                "Accidental host"
            ),
            correctIndex = 1,
            explanation = "Bulinus snails harbor the immature asexual larval stages (intermediate host), while humans harbor the adult sexual worms (definitive host).",
            slideRef = 15
        ),
        QuizItem(
            id = "para_quiz3",
            module = CourseModule.INTRO_PARASITOLOGY,
            question = "A housefly (Musca domestica) transferring Entamoeba histolytica cysts from feces to food acts as a:",
            options = listOf("Biological vector", "Reservoir host", "Mechanical vector", "Definitive host"),
            correctIndex = 2,
            explanation = "Because E. histolytica cysts do not multiply or develop inside the housefly, Musca domestica serves strictly as a mechanical vector.",
            slideRef = 17
        ),
        QuizItem(
            id = "para_quiz4",
            module = CourseModule.INTRO_PARASITOLOGY,
            question = "Which parasite is an example of a facultative parasite capable of both free-living and parasitic cycles?",
            options = listOf("Plasmodium falciparum", "Strongyloides stercoralis", "Taenia solium", "Pediculus humanus capitis"),
            correctIndex = 1,
            explanation = "Strongyloides stercoralis can live freely in soil or become parasitic in humans, whereas Plasmodium falciparum is strictly obligatory.",
            slideRef = 12
        ),
        QuizItem(
            id = "para_quiz5",
            module = CourseModule.INTRO_PARASITOLOGY,
            question = "Which pair correctly matches a flatworm group with a representative trematode (fluke)?",
            options = listOf(
                "Cestoda — Ascaris lumbricoides",
                "Trematoda — Schistosoma & Fasciola hepatica",
                "Nematoda — Taenia saginata",
                "Protozoa — Enterobius vermicularis"
            ),
            correctIndex = 1,
            explanation = "Trematodes (flukes) are leaf-shaped flatworms that include blood flukes (Schistosoma spp.) and liver flukes (Fasciola hepatica, Clonorchis sinensis).",
            slideRef = 22
        )
    )
}
