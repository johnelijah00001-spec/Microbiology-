package com.example.data

object IntroVirologyModuleData {

    val learningObjectives = listOf(
        "Define key virology terms including virion, capsid, capsomeres, envelope, nucleocapsid, defective virus, and helper virus.",
        "Describe general characteristics of viruses.",
        "Explain viral structural components and their functions.",
        "Classify viruses by morphology, capsid symmetry, and nucleic acid type.",
        "Outline modes of transmission, oncogenic viruses, and the viral replicative cycle."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "Introduction to Virology", SlideCategory.INTRODUCTION, listOf("Session 1C lecture by Mr. Vianey.")),
        DocumentSlideSummary(2, "Learning Tasks", SlideCategory.INTRODUCTION, listOf("Terminologies, characteristics, viral structure, classification, and reproductive cycle.")),
        DocumentSlideSummary(3, "Definitions: Virology, Capsid & Capsomeres", SlideCategory.DEFINITIONS, listOf("Virology: study of viruses.", "Capsid: protein coat protecting viral nucleic acid, composed of protein subunits called capsomeres.")),
        DocumentSlideSummary(4, "Defective & Helper Viruses", SlideCategory.DEFINITIONS, listOf("Defective virus cannot replicate independently and requires a helper virus to supply missing functions.")),
        DocumentSlideSummary(5, "Envelope, Nucleocapsid & Virion", SlideCategory.DEFINITIONS, listOf("Envelope: outer lipoprotein membrane.", "Nucleocapsid: nucleic acid plus capsid.", "Virion: complete infectious virus particle.")),
        DocumentSlideSummary(6, "General Characteristics of Viruses", SlideCategory.STRUCTURE, listOf("20–300 nm size, akaryotic, DNA or RNA (never both), obligate intracellular parasites, non-motile, grown in living cells.")),
        DocumentSlideSummary(7, "Overview of Viral Structure", SlideCategory.STRUCTURE, listOf("Core nucleic acid wrapped in a protein capsid and sometimes a host-derived lipid envelope.")),
        DocumentSlideSummary(8, "Envelope & Surface Spikes", SlideCategory.STRUCTURE, listOf("Glycoprotein spikes project from the envelope to mediate host receptor attachment.")),
        DocumentSlideSummary(9, "Viral Components Functions Table", SlideCategory.STRUCTURE, listOf("Core: genetic genome; Capsid: protection & attachment; Envelope: entry & immune interaction.")),
        DocumentSlideSummary(10, "Tegument & Matrix Proteins", SlideCategory.STRUCTURE, listOf("Matrix and tegument layers link the capsid to the outer envelope and assist assembly.")),
        DocumentSlideSummary(11, "Classification by Morphology", SlideCategory.CLASSIFICATION, listOf("Viruses are grouped by presence of an envelope (enveloped vs naked) and capsid symmetry.")),
        DocumentSlideSummary(12, "Enveloped Viruses", SlideCategory.CLASSIFICATION, listOf("Examples: Influenza virus, RSV, Herpesviruses, Measles, and Mumps.")),
        DocumentSlideSummary(13, "Non-Enveloped (Naked) Viruses", SlideCategory.CLASSIFICATION, listOf("Examples: Poliovirus, Hepatitis A & E viruses, Enteroviruses, HPV, and Adenovirus.")),
        DocumentSlideSummary(14, "Capsid Symmetry Overview", SlideCategory.CLASSIFICATION, listOf("Three main capsid symmetries: helical, icosahedral, and complex.")),
        DocumentSlideSummary(15, "Helical Symmetry", SlideCategory.CLASSIFICATION, listOf("Families: Orthomyxoviridae, Bunyaviridae, Rhabdoviridae, Paramyxoviridae, and Filoviridae.")),
        DocumentSlideSummary(16, "Icosahedral Symmetry (RNA)", SlideCategory.CLASSIFICATION, listOf("RNA icosahedral families: Picornaviridae, Reoviridae, Togaviridae, and Flaviviridae.")),
        DocumentSlideSummary(17, "Icosahedral Symmetry (DNA)", SlideCategory.CLASSIFICATION, listOf("DNA icosahedral families: Adenoviridae, Papillomaviridae, and Parvoviridae (B19).")),
        DocumentSlideSummary(18, "Complex Symmetry", SlideCategory.CLASSIFICATION, listOf("Complex architectures include Poxviridae and pleomorphic/complex virion arrangements.")),
        DocumentSlideSummary(19, "Complex Virus Families", SlideCategory.CLASSIFICATION, listOf("Lecture groups Poxviridae, Retroviridae (HIV), Arenaviridae, and Coronaviridae in this section.")),
        DocumentSlideSummary(20, "Morphology Diagram Comparison", SlideCategory.CLASSIFICATION, listOf("Visual comparison of helical, polyhedral/icosahedral, spherical enveloped, and complex bacteriophage shapes.")),
        DocumentSlideSummary(21, "Structural Summary Recap", SlideCategory.CLASSIFICATION, listOf("Links symmetry and envelope status to environmental stability.")),
        DocumentSlideSummary(22, "Classification by Nucleic Acid", SlideCategory.CLASSIFICATION, listOf("Divided into RNA viruses (~75% of all viruses) and DNA viruses.")),
        DocumentSlideSummary(23, "Single-Stranded & Double-Stranded RNA", SlideCategory.CLASSIFICATION, listOf("ssRNA: Measles, Mumps, HIV, Ebola. dsRNA: Bluetongue virus.")),
        DocumentSlideSummary(24, "Enveloped RNA Virus Families", SlideCategory.CLASSIFICATION, listOf("Togaviridae, Flaviviridae, Retroviridae, Paramyxoviridae, Orthomyxoviridae, Coronaviridae, Filoviridae, Bunyaviridae, Arenaviridae.")),
        DocumentSlideSummary(25, "Non-Enveloped RNA Families", SlideCategory.CLASSIFICATION, listOf("Includes Picornaviridae and dsRNA Reoviridae (e.g., Rotavirus).")),
        DocumentSlideSummary(26, "RNA Families Reference Table", SlideCategory.CLASSIFICATION, listOf("Summarizes strand polarity and envelope presence among RNA pathogens.")),
        DocumentSlideSummary(27, "DNA Virus Nucleic Acids", SlideCategory.CLASSIFICATION, listOf("Single-stranded DNA (Parvovirus B19) vs double-stranded DNA (Herpesviruses, HBV).")),
        DocumentSlideSummary(28, "Enveloped DNA Families", SlideCategory.CLASSIFICATION, listOf("Herpesviridae, Poxviridae, and Hepadnaviridae.")),
        DocumentSlideSummary(29, "Non-Enveloped DNA Families", SlideCategory.CLASSIFICATION, listOf("Parvoviridae, Papovaviridae, and Adenoviridae.")),
        DocumentSlideSummary(30, "DNA vs RNA Comparison", SlideCategory.CLASSIFICATION, listOf("Contrasts genome type, envelope status, and capsid symmetry.")),
        DocumentSlideSummary(31, "Modes of Viral Transmission", SlideCategory.REPLICATION, listOf("Transmission routes: direct contact, inhalation, fecal-oral, arthropod vectors, and blood transfusion.")),
        DocumentSlideSummary(32, "Respiratory & Contact Routes", SlideCategory.REPLICATION, listOf("Aerosols and close mucosal contact transmit respiratory and herpes viruses.")),
        DocumentSlideSummary(33, "Fecal-Oral & Parenteral Spread", SlideCategory.REPLICATION, listOf("Enteroviruses/Rotavirus spread fecal-orally; HIV and HBV via blood or sexual contact.")),
        DocumentSlideSummary(34, "Vector-Borne Viral Transmission", SlideCategory.REPLICATION, listOf("Arboviruses in Togaviridae, Flaviviridae, and Bunyaviridae spread via mosquitoes or ticks.")),
        DocumentSlideSummary(35, "Oncogenic Viruses", SlideCategory.DISEASES, listOf("Viruses associated with human malignancies: HPV, EBV, HHV-8 (KSHV), HBV, and HCV.")),
        DocumentSlideSummary(36, "Mechanisms of Viral Oncogenesis", SlideCategory.DISEASES, listOf("Chronic inflammation or viral interference with host cell-cycle regulation.")),
        DocumentSlideSummary(37, "Viral Replicative Cycle Overview", SlideCategory.REPLICATION, listOf("Seven core steps: Attachment, Entry, Uncoating, Integration, Replication, Assembly, and Release.")),
        DocumentSlideSummary(38, "dsDNA Replication Pathway", SlideCategory.REPLICATION, listOf("Shows transcription to viral mRNA, genome synthesis, protein translation, and virion release.")),
        DocumentSlideSummary(39, "Nucleobases & Base Pairing", SlideCategory.REPLICATION, listOf("DNA bases: A-T and G-C. RNA bases: A-U and G-C.")),
        DocumentSlideSummary(40, "HIV 7-Step Replicative Cycle", SlideCategory.REPLICATION, listOf("Binding/fusion -> reverse transcription -> integration -> transcription -> translation -> assembly -> budding/maturation.")),
        DocumentSlideSummary(41, "Assembly & Release Stage", SlideCategory.REPLICATION, listOf("Naked viruses often release by cell lysis; enveloped viruses typically bud from host membranes.")),
        DocumentSlideSummary(42, "Replication Summary Diagram", SlideCategory.REPLICATION, listOf("Integrates attachment through progeny virion release.")),
        DocumentSlideSummary(43, "Key Points", SlideCategory.ASSESSMENT, listOf("Highlights akaryotic nature, capsid symmetry, nucleic acid division, and obligate intracellular replication.")),
        DocumentSlideSummary(44, "Review Questions", SlideCategory.ASSESSMENT, listOf("Five study questions covering terminology, characteristics, symmetry, DNA/RNA families, and replication.")),
        DocumentSlideSummary(45, "Key References", SlideCategory.ASSESSMENT, listOf("Standard medical virology and microbiology references."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "vir_virion",
            module = CourseModule.INTRO_VIROLOGY,
            term = "Virion & Nucleocapsid",
            badge = "Complete Particle",
            definition = "A virion is the complete extracellular infectious virus particle; the nucleocapsid consists of the viral nucleic acid enclosed inside its protein capsid.",
            detailsTitle = "Viral Particle Organization",
            details = listOf(
                "20–300 nm diameter; akaryotic (lacks cellular organelles)",
                "Contains either DNA or RNA, never both",
                "Obligate intracellular parasite; non-motile and cultured in living cells"
            ),
            examples = listOf("Envelope (lipoprotein layer) may surround the nucleocapsid"),
            slideRef = 5
        ),
        KeyTerm(
            id = "vir_capsid",
            module = CourseModule.INTRO_VIROLOGY,
            term = "Capsid & Capsomeres",
            badge = "Protein Shell",
            definition = "The capsid is the protective protein coat enclosing viral genetic material, built from repeating structural subunits called capsomeres.",
            detailsTitle = "Roles of Capsid & Envelope Spikes",
            details = listOf(
                "Protects fragile nucleic acid from host nucleases",
                "Mediates receptor binding in naked viruses",
                "Glycoprotein spikes on enveloped viruses drive attachment and fusion"
            ),
            examples = listOf("Helical", "Icosahedral", "Complex"),
            slideRef = 3
        ),
        KeyTerm(
            id = "vir_defective",
            module = CourseModule.INTRO_VIROLOGY,
            term = "Defective & Helper Virus",
            badge = "Replication Dependency",
            definition = "A defective virus lacks functional genes needed for autonomous replication and depends on a co-infecting helper virus to complete its life cycle.",
            detailsTitle = "Core Concept",
            details = listOf(
                "Defective viruses have incomplete or mutated genomes",
                "Helper virus supplies missing replication enzymes or structural proteins"
            ),
            slideRef = 4
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "vir_symmetry",
            module = CourseModule.INTRO_VIROLOGY,
            title = "Capsid Symmetry Classification",
            badge = "Morphology",
            description = "Arrangement of capsomeres defines viral geometry.",
            items = listOf(
                "Helical: Orthomyxoviridae, Bunyaviridae, Rhabdoviridae, Paramyxoviridae, Filoviridae",
                "Icosahedral (RNA): Picornaviridae, Reoviridae, Togaviridae, Flaviviridae",
                "Icosahedral (DNA): Adenoviridae, Papillomaviridae, Parvoviridae (B19)",
                "Complex / Pleomorphic: Poxviridae, Retroviridae (HIV), Arenaviridae, Coronaviridae"
            ),
            slideRef = 14
        ),
        LabClassificationGroup(
            id = "vir_nucleic_acid",
            module = CourseModule.INTRO_VIROLOGY,
            title = "DNA vs RNA Virus Division",
            badge = "Genome Type",
            description = "RNA viruses make up roughly 75% of all viruses; genomes may be ss or ds.",
            items = listOf(
                "Enveloped RNA: Togaviridae, Flaviviridae, Retroviridae, Paramyxoviridae, Orthomyxoviridae, Coronaviridae, Filoviridae, Bunyaviridae, Arenaviridae",
                "Non-Enveloped RNA: Picornaviridae (ssRNA) and Reoviridae/Rotavirus (dsRNA)",
                "Enveloped DNA: Herpesviridae, Poxviridae, Hepadnaviridae (dsDNA)",
                "Non-Enveloped DNA: Parvoviridae (ssDNA B19), Papovaviridae, Adenoviridae"
            ),
            slideRef = 22
        ),
        LabClassificationGroup(
            id = "vir_replication",
            module = CourseModule.INTRO_VIROLOGY,
            title = "Viral Replicative Cycle (7 Stages)",
            badge = "Life Cycle",
            description = "Sequential intracellular steps used to generate progeny virions.",
            items = listOf(
                "1. Attachment -> 2. Entry -> 3. Uncoating",
                "4. Integration (in retroviruses/selected DNA viruses) -> 5. Replication & protein synthesis",
                "6. Assembly -> 7. Release (lysis or budding)"
            ),
            slideRef = 37
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "vir_env_rna",
            module = CourseModule.INTRO_VIROLOGY,
            species = "Enveloped RNA Viruses (Influenza, Measles, HIV, Ebola)",
            groupLabel = "RNA Viruses (~75%)",
            stainAndMorphology = "Helical or complex/retroviral capsid with lipid envelope + spikes",
            keyCharacteristics = listOf("RNA genome (mostly ssRNA); HIV replicates via reverse transcription and integration (7-step cycle)"),
            diseases = listOf("Influenza, Measles, Mumps, AIDS (HIV), Ebola hemorrhagic fever"),
            specimens = listOf("Respiratory swabs", "Whole blood / plasma", "Throat / nasopharyngeal secretions"),
            diagnosticTechniques = listOf("RT-PCR", "Serology / ELISA", "Antigen detection"),
            drugsOfChoice = listOf("Antiretroviral therapy (HIV)", "Supportive & targeted antivirals per family"),
            slideRef = 24
        ),
        BacterialProfile(
            id = "vir_naked_rna",
            module = CourseModule.INTRO_VIROLOGY,
            species = "Non-Enveloped RNA Viruses (Poliovirus, HAV, HEV, Rotavirus)",
            groupLabel = "Naked RNA",
            stainAndMorphology = "Icosahedral naked capsid (Picornaviridae ssRNA; Reoviridae dsRNA)",
            keyCharacteristics = listOf("Stable in acid/GI tract due to lack of lipid envelope", "Reoviridae carry segmented dsRNA"),
            diseases = listOf("Poliomyelitis", "Hepatitis A & E", "Viral gastroenteritis (Rotavirus)"),
            specimens = listOf("Stool", "Throat swab", "Serum (serology)"),
            diagnosticTechniques = listOf("PCR / RT-PCR", "ELISA antigen/antibody", "Cell culture"),
            drugsOfChoice = listOf("Supportive rehydration", "Prevention via vaccination (Polio, Rotavirus, HAV)"),
            slideRef = 25
        ),
        BacterialProfile(
            id = "vir_oncogenic",
            module = CourseModule.INTRO_VIROLOGY,
            species = "Oncogenic Viruses (HPV, EBV, HHV-8, HBV, HCV)",
            groupLabel = "Tumor-Associated Viruses",
            stainAndMorphology = "Mostly DNA viruses (HPV, EBV, HHV-8, HBV) plus RNA flavivirus (HCV)",
            keyCharacteristics = listOf("Can transform infected host cells or drive chronic cellular proliferation"),
            diseases = listOf("Cervical/anogenital carcinoma (HPV)", "Burkitt's lymphoma (EBV)", "Kaposi sarcoma (HHV-8)", "Hepatocellular carcinoma (HBV/HCV)"),
            specimens = listOf("Biopsy", "Serum / blood", "Cervical or lesion swabs"),
            diagnosticTechniques = listOf("PCR", "Histopathology", "Serology (HBsAg, anti-HCV)"),
            drugsOfChoice = listOf("Preventive vaccines (HPV, HBV)", "Antivirals (HBV/HCV) and oncology care"),
            slideRef = 35
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "vir_q1",
            module = CourseModule.INTRO_VIROLOGY,
            number = 1,
            question = "Define virion, capsid, capsomeres, nucleocapsid, defective virus, and helper virus.",
            slideRef = 3,
            keyPoints = listOf(
                "Virion: complete infectious virus particle; Nucleocapsid: nucleic acid + capsid.",
                "Capsid: protective protein shell made of capsomere subunits.",
                "Defective virus cannot replicate alone and relies on a helper virus."
            )
        ),
        DocumentQuestion(
            id = "vir_q2",
            module = CourseModule.INTRO_VIROLOGY,
            number = 2,
            question = "State five general characteristics of viruses.",
            slideRef = 6,
            keyPoints = listOf(
                "20–300 nm in size, akaryotic, and non-motile.",
                "Contain either DNA or RNA (never both).",
                "Obligate intracellular parasites cultured only inside living host cells."
            )
        ),
        DocumentQuestion(
            id = "vir_q3",
            module = CourseModule.INTRO_VIROLOGY,
            number = 3,
            question = "Classify viruses according to capsid symmetry and give examples of each.",
            slideRef = 14,
            keyPoints = listOf(
                "Helical: Orthomyxoviridae, Paramyxoviridae, Filoviridae, Rhabdoviridae.",
                "Icosahedral: Picornaviridae, Reoviridae, Adenoviridae, Parvoviridae.",
                "Complex: Poxviridae, Retroviridae (HIV), Coronaviridae."
            )
        ),
        DocumentQuestion(
            id = "vir_q4",
            module = CourseModule.INTRO_VIROLOGY,
            number = 4,
            question = "List the five modes of viral transmission and five oncogenic viruses.",
            slideRef = 31,
            keyPoints = listOf(
                "Transmission: direct contact, inhalation, fecal-oral, arthropod vectors, and blood transfusion.",
                "Oncogenic viruses: HPV, EBV, HHV-8 (KSHV), HBV, and HCV."
            )
        ),
        DocumentQuestion(
            id = "vir_q5",
            module = CourseModule.INTRO_VIROLOGY,
            number = 5,
            question = "Outline the 7 steps of viral replication, including HIV.",
            slideRef = 37,
            keyPoints = listOf(
                "1. Attachment, 2. Entry, 3. Uncoating, 4. Integration (reverse transcription + integration in HIV), 5. Replication/translation, 6. Assembly, 7. Release."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "vir_quiz1",
            module = CourseModule.INTRO_VIROLOGY,
            question = "What percentage of known viruses contain an RNA genome?",
            options = listOf("About 25%", "About 50%", "About 75%", "100%"),
            correctIndex = 2,
            explanation = "According to the lecture notes, RNA viruses account for 75% of all viruses.",
            slideRef = 22
        ),
        QuizItem(
            id = "vir_quiz2",
            module = CourseModule.INTRO_VIROLOGY,
            question = "Which viral family is a non-enveloped double-stranded RNA (dsRNA) virus?",
            options = listOf("Reoviridae (e.g., Rotavirus)", "Orthomyxoviridae", "Herpesviridae", "Filoviridae"),
            correctIndex = 0,
            explanation = "Reoviridae (such as Rotavirus and Bluetongue) possess segmented dsRNA and lack a lipid envelope.",
            slideRef = 25
        ),
        QuizItem(
            id = "vir_quiz3",
            module = CourseModule.INTRO_VIROLOGY,
            question = "Which virus contains single-stranded DNA (ssDNA) with icosahedral naked symmetry?",
            options = listOf("Parvovirus B19", "Variola virus", "Cytomegalovirus", "Measles virus"),
            correctIndex = 0,
            explanation = "Parvoviridae (Parvovirus B19) are non-enveloped icosahedral ssDNA viruses.",
            slideRef = 27
        ),
        QuizItem(
            id = "vir_quiz4",
            module = CourseModule.INTRO_VIROLOGY,
            question = "Which set lists ONLY oncogenic viruses covered in Part 5?",
            options = listOf("HPV, EBV, HHV-8, HBV, HCV", "Poliovirus, Rotavirus, RSV, Ebola", "Adenovirus, Rhinovirus, Parvovirus B19", "VZV, Mumps, Bluetongue"),
            correctIndex = 0,
            explanation = "HPV, EBV, HHV-8 (KSHV), HBV, and HCV are highlighted as oncogenic viruses.",
            slideRef = 35
        ),
        QuizItem(
            id = "vir_quiz5",
            module = CourseModule.INTRO_VIROLOGY,
            question = "In RNA base pairing during transcription/replication, Adenine (A) pairs with:",
            options = listOf("Thymine (T)", "Uracil (U)", "Guanine (G)", "Cytosine (C)"),
            correctIndex = 1,
            explanation = "DNA pairs A-T and G-C, whereas RNA substitutes Uracil (U) to pair A-U.",
            slideRef = 39
        )
    )
}
