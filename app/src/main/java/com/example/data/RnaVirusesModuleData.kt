package com.example.data

object RnaVirusesModuleData {

    val learningObjectives = listOf(
        "Describe structural organization of RNA viruses (genome, capsid, envelope, glycoproteins).",
        "Describe general characteristics of RNA viruses including high mutation rates and replication sites.",
        "List RNA viruses of medical importance and explain their modes of transmission.",
        "Explain the 6-step viral replication cycle of RNA viruses (HIV model).",
        "List diseases caused by RNA viruses, diagnostic specimens, and laboratory detection techniques."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "RNA Virus", SlideCategory.INTRODUCTION, listOf("Presented by Mr. Vianey and Dr. Anisia.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Covers structure, characteristics, medically important RNA viruses, transmission, replication, diseases, specimens, and lab tests.")),
        DocumentSlideSummary(3, "Structural Organization: Viral Genome", SlideCategory.STRUCTURE, listOf("ssRNA or dsRNA genome; +ssRNA acts directly as mRNA while -ssRNA must be transcribed into +strand before translation.")),
        DocumentSlideSummary(4, "Structural Organization: Capsid & Envelope", SlideCategory.STRUCTURE, listOf("Protein capsid protects viral RNA and sets morphology; many RNA viruses possess a lipid envelope with glycoproteins.")),
        DocumentSlideSummary(5, "General Characteristics: Genome Polarity", SlideCategory.STRUCTURE, listOf("RNA instead of DNA; +ssRNA (e.g., Picornaviruses) vs -ssRNA requiring viral RNA-dependent RNA polymerase.")),
        DocumentSlideSummary(6, "General Characteristics: Mutation & Stability", SlideCategory.STRUCTURE, listOf("High mutation rate (lack of proofreading), cytoplasmic replication (except influenza in nucleus), and fragile RNA outside host.")),
        DocumentSlideSummary(7, "General Characteristics: Sensitivity & Acute Disease", SlideCategory.STRUCTURE, listOf("Enveloped RNA viruses are sensitive to heat, detergents, and desiccation; cause acute infections like influenza, measles, polio.")),
        DocumentSlideSummary(8, "RNA Viruses of Medical Importance I", SlideCategory.CLASSIFICATION, listOf("Measles, Mumps, Hepatitis, Influenza (H1N1), Dengue fever, Ebola, Poliovirus, Rabies, and Yellow fever viruses.")),
        DocumentSlideSummary(9, "RNA Viruses of Medical Importance II", SlideCategory.CLASSIFICATION, listOf("HIV, Rubella, Respiratory Syncytial Virus (RSV), Chikungunya, COVID-19, Rift Valley fever, Enteroviruses, Marburg, and Lassa virus.")),
        DocumentSlideSummary(10, "Modes of Transmission I", SlideCategory.REPLICATION, listOf("Direct contact/saliva (HIV, Marburg, rabies, mumps), fecal-oral (enteroviruses, rotaviruses, HAV, Lassa), droplets, and vertical transmission.")),
        DocumentSlideSummary(11, "Modes of Transmission II", SlideCategory.REPLICATION, listOf("Indirect fomite contact, vector bites (insect vectors for Chikungunya & Yellow fever; mechanical houseflies), and blood transfusion.")),
        DocumentSlideSummary(12, "Replication Cycle Step 1: Binding", SlideCategory.REPLICATION, listOf("HIV envelope glycoproteins bind CD4+ receptors on T-cells; viral envelope fuses with host membrane releasing RNA.")),
        DocumentSlideSummary(13, "Replication Cycle Step 2: Reverse Transcription", SlideCategory.REPLICATION, listOf("Unique to retroviruses: reverse transcriptase converts two strands of viral RNA into proviral DNA.")),
        DocumentSlideSummary(14, "Replication Cycle Steps 3 & 4: Integration & Transcription", SlideCategory.REPLICATION, listOf("Integrase inserts proviral DNA into host nuclear DNA; host enzymes transcribe viral mRNA sent to cytoplasm.")),
        DocumentSlideSummary(15, "Replication Cycle Step 5: Translation", SlideCategory.REPLICATION, listOf("Viral mRNA is translated on host cytoplasmic ribosomes into long polyprotein chains needed for new virions.")),
        DocumentSlideSummary(16, "Replication Cycle Step 6: Assembly, Maturation & Release", SlideCategory.REPLICATION, listOf("Viral protease cleaves polyproteins into structural proteins and enzymes (reverse transcriptase); mature virions bud off host cell.")),
        DocumentSlideSummary(17, "Diseases Caused by RNA Viruses I", SlideCategory.DISEASES, listOf("SARS, influenza, common cold, viral hepatitis, pneumonia, mumps, dengue (break-bone fever), and Ebola (EVD/EHF).")),
        DocumentSlideSummary(18, "Diseases Caused by RNA Viruses II", SlideCategory.DISEASES, listOf("Polio (infects spinal cord), HIV (weakens immunity), Chikungunya, Rift Valley fever, Yellow fever, Rubella, and Marburg hemorrhagic fever.")),
        DocumentSlideSummary(19, "Clinical Reference: Measles, RSV & Mumps", SlideCategory.CLINICAL, listOf("Visual comparison of generalized measles rash, RSV infant respiratory symptoms, and parotid swelling in mumps.")),
        DocumentSlideSummary(20, "Chikungunya Vector & Rash", SlideCategory.CLINICAL, listOf("Mosquito-borne Chikungunya virus transmission and characteristic cutaneous rash.")),
        DocumentSlideSummary(21, "Viral Hepatitis Clinical Overview", SlideCategory.CLINICAL, listOf("Diagram of hepatitis symptoms (jaundice, dark urine, RUQ pain) and progression to cirrhosis and end-stage liver disease.")),
        DocumentSlideSummary(22, "Influenza Symptoms Chart", SlideCategory.CLINICAL, listOf("Fever, muscle aches, chills, rhinitis, cough, weakness, sore throat, headache, and GI symptoms.")),
        DocumentSlideSummary(23, "Dengue Fever (Break-Bone Fever)", SlideCategory.CLINICAL, listOf("Mosquito vector and hallmark symptoms: high fever, retro-orbital eye pain, severe joint/bone pain, rash, and vomiting.")),
        DocumentSlideSummary(24, "Poliomyelitis Paralytic Sequelae", SlideCategory.CLINICAL, listOf("Clinical impact of poliovirus spinal cord motor neuron infection causing flaccid paralysis.")),
        DocumentSlideSummary(25, "Rubella (German Measles)", SlideCategory.CLINICAL, listOf("Characteristic facial and neck maculopapular rash of Rubella virus.")),
        DocumentSlideSummary(26, "Lassa Virus Transmission & Mortality", SlideCategory.CLINICAL, listOf("Multimammate mice shed virus in urine/feces contaminating food; 80% mild, 30% deafness, 20% severe, 1% mortality.")),
        DocumentSlideSummary(27, "Specimens for Detecting RNA Viruses", SlideCategory.DIAGNOSTICS, listOf("Nasopharyngeal/throat swab, buccal swab (saliva), blood/serum/plasma, stool, CSF, dried blood spot (DBS), and urine.")),
        DocumentSlideSummary(28, "Laboratory Detection Techniques", SlideCategory.DIAGNOSTICS, listOf("Serological techniques (ELISA, Western blot, Rapid Diagnostic Tests), Cell culture, and PCR (polymerase chain reaction).")),
        DocumentSlideSummary(29, "References", SlideCategory.ASSESSMENT, listOf("Standard medical microbiology texts including Becker & Silverton, Manson's, Jawetz, Levinson, and Cheesbrough."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "rna_polarity",
            module = CourseModule.RNA_VIRUSES,
            term = "Positive-Sense vs Negative-Sense ssRNA",
            badge = "Genome Polarity",
            definition = "Single-stranded RNA genomes are either +ssRNA (directly usable as mRNA by host ribosomes) or -ssRNA (must first be transcribed into +mRNA by viral RNA-dependent RNA polymerase).",
            detailsTitle = "Structural & Stability Traits",
            details = listOf(
                "+ssRNA example: Picornaviruses (poliovirus, enteroviruses)",
                "-ssRNA requires viral RNA-dependent RNA polymerase (RdRp) packaged in the virion",
                "RNA is chemically less stable than DNA; enveloped RNA viruses are sensitive to heat, detergents, and desiccation"
            ),
            examples = listOf("+ssRNA", "-ssRNA", "dsRNA", "Lipid Envelope"),
            slideRef = 5
        ),
        KeyTerm(
            id = "rna_mutation",
            module = CourseModule.RNA_VIRUSES,
            term = "High Mutation Rate & Cytoplasmic Replication",
            badge = "Evolution & Site",
            definition = "RNA viruses mutate rapidly due to lack of polymerase proofreading, aiding immune escape; most replicate in the host cytoplasm except influenza viruses in the nucleus.",
            detailsTitle = "Clinical Significance",
            details = listOf(
                "Lack of proofreading leads to antigenic variation (e.g., Influenza, HIV)",
                "Cytoplasmic replication is standard; Influenza is the notable nuclear exception",
                "Causes many acute infections such as influenza, measles, and polio"
            ),
            slideRef = 6
        ),
        KeyTerm(
            id = "rna_hiv_cycle",
            module = CourseModule.RNA_VIRUSES,
            term = "6-Step Retroviral Replication Cycle (HIV)",
            badge = "Retrovirus Cycle",
            definition = "HIV binds CD4+ T-cell receptors, converts ssRNA into proviral DNA via reverse transcriptase, integrates into host DNA via integrase, transcribes/translates proteins, and matures via protease.",
            detailsTitle = "Key Viral Enzymes",
            details = listOf(
                "Reverse transcriptase: synthesizes proviral DNA from viral RNA",
                "Integrase: inserts proviral DNA into host cell chromosomal DNA",
                "Protease: cleaves viral polyproteins during assembly & budding maturation"
            ),
            examples = listOf("Binding (CD4+)", "Reverse Transcription", "Integration", "Budding"),
            slideRef = 12
        ),
        KeyTerm(
            id = "rna_lab_dx",
            module = CourseModule.RNA_VIRUSES,
            term = "RNA Virus Specimens & Detection",
            badge = "Diagnostics",
            definition = "Detected from respiratory swabs, saliva, serum/plasma, stool, CSF, dried blood spots (DBS), or urine using serology (ELISA, Western blot, RDTs), cell culture, and PCR.",
            detailsTitle = "Primary Assays",
            details = listOf(
                "Serological tests: ELISA, Western blot, Rapid Diagnostic Tests (RDTs)",
                "Molecular detection: PCR (polymerase chain reaction)",
                "Viral isolation: Cell culture"
            ),
            slideRef = 28
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "rna_transmission_routes",
            module = CourseModule.RNA_VIRUSES,
            title = "Modes of RNA Virus Transmission",
            badge = "7 Routes",
            description = "Major epidemiologic pathways spread by medically important RNA viruses.",
            items = listOf(
                "Direct contact & saliva: HIV, Marburg, rabies, mumps, measles, influenza",
                "Faecal-oral ingestion: Enteroviruses, rotaviruses, hepatitis A virus, Lassa virus",
                "Airborne droplets: Influenza, measles, mumps, RSV, poliovirus, rubella, COVID-19",
                "Vertical (mother-to-child): HIV, viral hepatitis, rubella",
                "Vector-borne & blood transfusion: Chikungunya, Yellow fever, Dengue; HIV & HCV via blood products"
            ),
            slideRef = 10
        ),
        LabClassificationGroup(
            id = "rna_specimens_methods",
            module = CourseModule.RNA_VIRUSES,
            title = "Specimens & Laboratory Techniques",
            badge = "Lab Workup",
            description = "Clinical samples and diagnostic modalities used to identify RNA viral infections.",
            items = listOf(
                "Swabs & secretions: Nasopharyngeal/throat swab, buccal swab (saliva)",
                "Blood & body fluids: Serum/plasma, Dried Blood Spot (DBS), CSF, urine, stool",
                "Serology: ELISA, Western blot, Rapid Diagnostic Tests (RDTs)",
                "Molecular & Culture: PCR (polymerase chain reaction) and cell culture"
            ),
            slideRef = 27
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "rna_hiv",
            module = CourseModule.RNA_VIRUSES,
            species = "Human Immunodeficiency Virus (HIV)",
            groupLabel = "Retroviridae • +ssRNA",
            stainAndMorphology = "Enveloped diploid ssRNA retrovirus with reverse transcriptase, integrase & protease",
            keyCharacteristics = listOf("Binds CD4+ T-cells; weakens immune system leading to opportunistic diseases"),
            diseases = listOf("HIV infection & AIDS-related opportunistic conditions"),
            specimens = listOf("Blood (serum/plasma)", "Dried Blood Spot (DBS)"),
            diagnosticTechniques = listOf("Rapid Diagnostic Tests (RDTs)", "ELISA", "Western blot", "PCR"),
            drugsOfChoice = listOf("Antiretroviral targets: Reverse transcriptase, Integrase & Protease inhibitors"),
            slideRef = 12
        ),
        BacterialProfile(
            id = "rna_influenza_rsv",
            module = CourseModule.RNA_VIRUSES,
            species = "Influenza (H1N1) & RSV",
            groupLabel = "Respiratory RNA Viruses",
            stainAndMorphology = "Enveloped RNA viruses; Influenza uniquely replicates in host cell nucleus",
            keyCharacteristics = listOf("High mutation rate; spread via airborne respiratory droplets"),
            diseases = listOf("Influenza (fever, chills, cough, myalgia)", "RSV bronchiolitis/pneumonia", "SARS & COVID-19"),
            specimens = listOf("Nasopharyngeal / throat swab", "Buccal swab"),
            diagnosticTechniques = listOf("PCR", "Rapid antigen/serological tests", "Cell culture"),
            drugsOfChoice = listOf("Supportive respiratory care & targeted antivirals / vaccination"),
            slideRef = 22
        ),
        BacterialProfile(
            id = "rna_mmr",
            module = CourseModule.RNA_VIRUSES,
            species = "Measles, Mumps & Rubella Viruses",
            groupLabel = "Childhood Exanthems & Droplet",
            stainAndMorphology = "Enveloped ssRNA viruses sensitive to heat, detergents, and desiccation",
            keyCharacteristics = listOf("Transmitted by droplets, saliva, or vertically (Rubella)"),
            diseases = listOf("Measles rash", "Mumps parotitis", "Rubella (German measles)"),
            specimens = listOf("Throat/buccal swab", "Serum", "Urine"),
            diagnosticTechniques = listOf("ELISA serology", "PCR"),
            drugsOfChoice = listOf("Supportive care & preventive MMR immunization"),
            slideRef = 19
        ),
        BacterialProfile(
            id = "rna_vhf_arbo",
            module = CourseModule.RNA_VIRUSES,
            species = "Dengue, Chikungunya, Ebola, Marburg & Lassa",
            groupLabel = "Arboviruses & Hemorrhagic Fevers",
            stainAndMorphology = "Enveloped RNA viruses transmitted via mosquitoes, rodents, or body fluids",
            keyCharacteristics = listOf("Lassa spread by multimammate mice; Ebola/Marburg via direct body fluid contact"),
            diseases = listOf("Dengue (break-bone fever)", "Chikungunya", "Yellow fever & Rift Valley fever", "Ebola/Marburg hemorrhagic fever", "Lassa fever (deafness risk)"),
            specimens = listOf("Blood / serum / plasma", "Urine"),
            diagnosticTechniques = listOf("ELISA", "PCR", "Rapid diagnostic tests"),
            drugsOfChoice = listOf("Strict isolation, fluid resuscitation & supportive intensive care"),
            slideRef = 26
        ),
        BacterialProfile(
            id = "rna_polio_entero",
            module = CourseModule.RNA_VIRUSES,
            species = "Poliovirus & Enteroviruses",
            groupLabel = "Picornaviridae • +ssRNA",
            stainAndMorphology = "Non-enveloped +ssRNA genome acting directly as mRNA",
            keyCharacteristics = listOf("Fecal-oral and droplet spread; acid/environment stable vs enveloped viruses"),
            diseases = listOf("Poliomyelitis (infects spinal cord causing paralysis)", "Enteroviral gastroenteritis/meningitis"),
            specimens = listOf("Stool", "Cerebrospinal fluid (CSF)", "Throat swab"),
            diagnosticTechniques = listOf("PCR", "Cell culture", "Serology"),
            drugsOfChoice = listOf("Polio vaccination prevention & rehabilitative support"),
            slideRef = 24
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "rna_q1",
            module = CourseModule.RNA_VIRUSES,
            number = 1,
            question = "Distinguish between positive-sense (+ssRNA) and negative-sense (-ssRNA) viruses.",
            slideRef = 5,
            keyPoints = listOf(
                "+ssRNA viruses (e.g., Picornaviruses) have a genome that acts directly as mRNA for translation on host ribosomes.",
                "-ssRNA viruses must first be transcribed into complementary +mRNA by viral RNA-dependent RNA polymerase before translation."
            )
        ),
        DocumentQuestion(
            id = "rna_q2",
            module = CourseModule.RNA_VIRUSES,
            number = 2,
            question = "Why do RNA viruses exhibit a higher mutation rate than DNA viruses, and where do most replicate?",
            slideRef = 6,
            keyPoints = listOf(
                "RNA polymerases lack proofreading mechanisms, causing high mutation rates and immune escape.",
                "Most RNA viruses replicate in the host cytoplasm, though Influenza viruses are a key exception replicating in the nucleus."
            )
        ),
        DocumentQuestion(
            id = "rna_q3",
            module = CourseModule.RNA_VIRUSES,
            number = 3,
            question = "Outline the 6 steps of the HIV retroviral replication cycle.",
            slideRef = 12,
            keyPoints = listOf(
                "1. Binding to CD4+ T-cell receptor & fusion  2. Reverse transcription (RNA -> proviral DNA).",
                "3. Integration into host DNA via integrase  4. Transcription to mRNA.",
                "5. Translation of viral polyproteins  6. Assembly, protease cleavage/maturation & budding release."
            )
        ),
        DocumentQuestion(
            id = "rna_q4",
            module = CourseModule.RNA_VIRUSES,
            number = 4,
            question = "List five specimens and three laboratory techniques used to detect RNA viruses.",
            slideRef = 27,
            keyPoints = listOf(
                "Specimens: Nasopharyngeal/throat swab, buccal (saliva) swab, serum/plasma, stool, CSF, dried blood spot (DBS), and urine.",
                "Techniques: Serology (ELISA, Western blot, Rapid Diagnostic Tests), Cell culture, and PCR."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "rna_quiz1",
            module = CourseModule.RNA_VIRUSES,
            question = "Which enzyme must a negative-sense (-ssRNA) virus use to produce translatable mRNA?",
            options = listOf(
                "Host DNA polymerase",
                "Viral RNA-dependent RNA polymerase",
                "Integrase",
                "Protease"
            ),
            correctIndex = 1,
            explanation = "Negative-sense (-ssRNA) genomes cannot be translated directly and must be transcribed into complementary mRNA by viral RNA-dependent RNA polymerase.",
            slideRef = 5
        ),
        QuizItem(
            id = "rna_quiz2",
            module = CourseModule.RNA_VIRUSES,
            question = "Which RNA virus is a notable exception that replicates inside the host cell nucleus rather than the cytoplasm?",
            options = listOf("Poliovirus", "Influenza virus", "Dengue virus", "Ebola virus"),
            correctIndex = 1,
            explanation = "RNA viruses typically replicate in the cytoplasm, though Influenza viruses replicate in the nucleus.",
            slideRef = 6
        ),
        QuizItem(
            id = "rna_quiz3",
            module = CourseModule.RNA_VIRUSES,
            question = "During the HIV replication cycle, which enzyme inserts proviral DNA into the host cell's chromosomal DNA?",
            options = listOf("Integrase", "Protease", "Neuraminidase", "Helicase"),
            correctIndex = 0,
            explanation = "After reverse transcription forms proviral DNA, the viral enzyme integrase integrates it into the host nucleus DNA.",
            slideRef = 14
        ),
        QuizItem(
            id = "rna_quiz4",
            module = CourseModule.RNA_VIRUSES,
            question = "Lassa virus is transmitted primarily via food contaminated with urine and feces from which reservoir?",
            options = listOf("Aedes mosquitoes", "Multimammate mice", "Houseflies", "Domestic dogs"),
            correctIndex = 1,
            explanation = "Multimammate mice native to West Africa shed Lassa virus in feces and urine onto food; severe disease carries a 30% risk of permanent deafness.",
            slideRef = 26
        ),
        QuizItem(
            id = "rna_quiz5",
            module = CourseModule.RNA_VIRUSES,
            question = "Which diagnostic group accurately lists laboratory methods for detecting RNA viruses?",
            options = listOf(
                "Ziehl-Neelsen stain and KOH mount",
                "ELISA, Western blot, Rapid Diagnostic Tests, Cell culture, and PCR",
                "India ink and Gram stain only",
                "Blood agar hemolysis and coagulase test"
            ),
            correctIndex = 1,
            explanation = "RNA viruses are detected via serology (ELISA, Western blot, RDTs), cell culture, and PCR.",
            slideRef = 28
        )
    )
}
