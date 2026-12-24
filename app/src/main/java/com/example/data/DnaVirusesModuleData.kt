package com.example.data

object DnaVirusesModuleData {

    val learningObjectives = listOf(
        "Describe structural organization and general characteristics of DNA viruses.",
        "List medically important DNA viruses.",
        "Explain modes of transmission and the DNA virus replicative cycle.",
        "Describe diseases, specimens, lab diagnosis, and treatments for CMV, EBV, VZV, Adenovirus, Variola, and HPV."
    )

    val slides = listOf(
        DocumentSlideSummary(1, "DNA Viruses", SlideCategory.INTRODUCTION, listOf("Presented by Mr. Vianey.")),
        DocumentSlideSummary(2, "Learning Objectives", SlideCategory.INTRODUCTION, listOf("Covers structural organization, characteristics, medically important DNA viruses, replication, diseases, specimens, and diagnostics.")),
        DocumentSlideSummary(3, "Structural Organization: Genome", SlideCategory.STRUCTURE, listOf("DNA genome can be dsDNA or ssDNA, arranged linearly (Adenovirus, Herpesvirus) or circularly (Papillomavirus).")),
        DocumentSlideSummary(4, "Structural Organization: Capsid", SlideCategory.STRUCTURE, listOf("Protective protein capsid built of capsomeres; icosahedral (Adenoviridae/Papillomaviridae) or complex brick-shaped (Poxviridae).")),
        DocumentSlideSummary(5, "Structural Organization: Envelope", SlideCategory.STRUCTURE, listOf("Optional host-derived lipid bilayer studded with viral glycoproteins for attachment and entry.")),
        DocumentSlideSummary(6, "Characteristics of DNA Viruses", SlideCategory.STRUCTURE, listOf("20–300 nm, akaryotic, DNA-only genome, obligate intracellular replication, low mutation rate vs RNA viruses.")),
        DocumentSlideSummary(7, "Nuclear vs Cytoplasmic Replication", SlideCategory.REPLICATION, listOf("Most DNA viruses replicate in the host cell nucleus; Poxviruses are the key exception replicating in the cytoplasm.")),
        DocumentSlideSummary(8, "DNA Virus Replicative Cycle: Overview", SlideCategory.REPLICATION, listOf("Extracellularly inert; act as genetic-level parasites using host machinery.")),
        DocumentSlideSummary(9, "Early Cycle: Attachment to Uncoating", SlideCategory.REPLICATION, listOf("1. Attachment -> 2. Penetration -> 3. Uncoating to release viral DNA toward the nucleus.")),
        DocumentSlideSummary(10, "Middle Cycle: Transcription & DNA Synthesis", SlideCategory.REPLICATION, listOf("4. Transcription to mRNA in nucleus -> 5. Translation on cytoplasmic ribosomes -> 6. Viral DNA replication.")),
        DocumentSlideSummary(11, "Late Cycle: Assembly, Maturation & Release", SlideCategory.REPLICATION, listOf("7. Assembly -> 8. Protease-mediated maturation -> 9. Release via lysis or budding.")),
        DocumentSlideSummary(12, "Medically Important DNA Viruses", SlideCategory.CLASSIFICATION, listOf("VZV, Cytomegalovirus (CMV), Epstein-Barr Virus (EBV), Human Papillomavirus (HPV), Adenovirus, and Variola virus.")),
        DocumentSlideSummary(13, "Cytomegalovirus (CMV) Overview", SlideCategory.DISEASES, listOf("'Cytomegalo' refers to markedly enlarged infected host cells; causes severe disease in infants and immunocompromised patients.")),
        DocumentSlideSummary(14, "CMV Modes of Transmission", SlideCategory.REPLICATION, listOf("Sexual contact, organ transplant, blood transfusion, saliva, breast milk, and transplacental congenital spread.")),
        DocumentSlideSummary(15, "CMV Clinical Diseases", SlideCategory.DISEASES, listOf("Pneumonia & hepatitis (immunocompromised), retinitis & enteritis (AIDS), congenital microcephaly/hearing loss, CMV mononucleosis.")),
        DocumentSlideSummary(16, "CMV Specimens & Diagnostic Tests", SlideCategory.DIAGNOSTICS, listOf("Urine/saliva culture (congenital), blood/CSF/BAL/vitreous PCR & serology, biopsy histology.")),
        DocumentSlideSummary(17, "CMV Lab Findings & Treatment", SlideCategory.TREATMENT, listOf("Cell culture shows enlarged CPE cells and 'Owl's eye' nuclear inclusions. Treated with Ganciclovir, Valganciclovir, Cidofovir.")),
        DocumentSlideSummary(18, "CMV 'Owl's Eye' Histology Image", SlideCategory.CLINICAL, listOf("Histopathologic view of characteristic Owl's eye intranuclear inclusion bodies.")),
        DocumentSlideSummary(19, "Epstein-Barr Virus (EBV) Diseases", SlideCategory.DISEASES, listOf("Causes Burkitt's lymphoma (especially East African children) and Infectious mononucleosis.")),
        DocumentSlideSummary(20, "EBV Transmission Routes", SlideCategory.REPLICATION, listOf("Saliva/oral secretions (kissing, shared drinks), blood transfusion, and organ transplantation.")),
        DocumentSlideSummary(21, "EBV Diagnosis & Management", SlideCategory.DIAGNOSTICS, listOf("Diagnosed using tumor aspirates and full blood picture (FBP); no effective specific antiviral drug is available.")),
        DocumentSlideSummary(22, "Burkitt's Lymphoma Clinical Images", SlideCategory.CLINICAL, listOf("Clinical photographs showing characteristic face and jaw tumor presentation.")),
        DocumentSlideSummary(23, "Varicella-Zoster Virus (VZV)", SlideCategory.DISEASES, listOf("Enveloped icosahedral Herpesviridae (dsDNA); transmitted by inhalation; causes chickenpox and shingles.")),
        DocumentSlideSummary(24, "Chickenpox (Varicella)", SlideCategory.DISEASES, listOf("Acute contagious childhood illness with fever, malaise, and itchy vesicular rash; preventable by varicella vaccine.")),
        DocumentSlideSummary(25, "Shingles (Herpes Zoster)", SlideCategory.DISEASES, listOf("Reactivation of latent VZV in sensory nerve ganglia causing painful unilateral vesicular rash; shingles vaccine in older adults.")),
        DocumentSlideSummary(26, "Shingles Clinical Rash Image", SlideCategory.CLINICAL, listOf("Dermatomal painful vesicular skin rash characteristic of Herpes Zoster.")),
        DocumentSlideSummary(27, "VZV Laboratory Diagnosis", SlideCategory.DIAGNOSTICS, listOf("Specimens: vesicle fluid, base scrapings, biopsy. Tests: Tzanck smear (multinucleated giant cells), serology, and viral DNA.")),
        DocumentSlideSummary(28, "Adenovirus Diseases", SlideCategory.DISEASES, listOf("Causes contagious respiratory tract infections, eye infections (conjunctivitis), GI infections, UTI, and myocarditis.")),
        DocumentSlideSummary(29, "Adenovirus Diagnosis & Treatment", SlideCategory.TREATMENT, listOf("Usually diagnosed clinically by signs and symptoms; most infections resolve without specific antiviral treatment.")),
        DocumentSlideSummary(30, "Variola Virus (Smallpox)", SlideCategory.DISEASES, listOf("Enveloped dsDNA Poxviridae causing Smallpox; spread via airborne inhalation or lesion/fomite contact.")),
        DocumentSlideSummary(31, "Smallpox Clinical Presentation I", SlideCategory.CLINICAL, listOf("Clinical photograph demonstrating generalized pustular smallpox lesions.")),
        DocumentSlideSummary(32, "Smallpox Clinical Presentation II", SlideCategory.CLINICAL, listOf("Facial and trunk distribution of smallpox rash lesions.")),
        DocumentSlideSummary(33, "Variola Diagnosis & Treatment", SlideCategory.TREATMENT, listOf("Diagnosed via serology and ELISA; managed with IV Cidofovir and Brincidofovir.")),
        DocumentSlideSummary(34, "Human Papillomavirus (HPV)", SlideCategory.DISEASES, listOf("Causes cutaneous warts and genital warts—the most common STI worldwide.")),
        DocumentSlideSummary(35, "HPV Cutaneous Lesion Image", SlideCategory.CLINICAL, listOf("Clinical appearance of papillomavirus epithelial wart.")),
        DocumentSlideSummary(36, "HPV Genital Warts Reference I", SlideCategory.CLINICAL, listOf("Clinical presentation of genital condylomata caused by HPV.")),
        DocumentSlideSummary(37, "HPV Genital Warts Reference II", SlideCategory.CLINICAL, listOf("Additional clinical morphology of genital HPV lesions.")),
        DocumentSlideSummary(38, "HPV Oral / Mucosal Manifestation", SlideCategory.CLINICAL, listOf("Mucosal papillomatous lesions linked to HPV contact transmission.")),
        DocumentSlideSummary(39, "HPV Perianal Presentation", SlideCategory.CLINICAL, listOf("Clinical evaluation image for genital and perianal warts.")),
        DocumentSlideSummary(40, "HPV Clinical Spectrum", SlideCategory.CLINICAL, listOf("Summary visual reference for wart recognition before procedural management.")),
        DocumentSlideSummary(41, "HPV Genital Warts Management", SlideCategory.TREATMENT, listOf("Managed by topical Trichloroacetic acid, Cryotherapy (liquid nitrogen), Electrocautery, or Surgical excision.")),
        DocumentSlideSummary(42, "Evaluation Questions", SlideCategory.ASSESSMENT, listOf("Four review questions on DNA virus diseases, CMV lab diagnosis, HPV management, and HPV transmission."))
    )

    val keyTerms = listOf(
        KeyTerm(
            id = "dna_structure",
            module = CourseModule.DNA_VIRUSES,
            term = "DNA Virus Architecture",
            badge = "Linear / Circular DNA",
            definition = "DNA viruses carry linear (Adenoviruses, Herpesviruses) or circular (Papillomaviruses) ssDNA or dsDNA inside an icosahedral or complex capsid, with an optional lipoprotein envelope.",
            detailsTitle = "Key General Properties",
            details = listOf(
                "20–300 nm diameter; lower mutation rate than RNA viruses",
                "Capable of acute, chronic, and latent infections (e.g., VZV in sensory ganglia)",
                "Most replicate inside the host nucleus—except Poxviruses in the cytoplasm"
            ),
            examples = listOf("Herpesviridae", "Adenoviridae", "Papillomaviridae", "Poxviridae"),
            slideRef = 3
        ),
        KeyTerm(
            id = "dna_cycle",
            module = CourseModule.DNA_VIRUSES,
            term = "9-Step DNA Virus Replication",
            badge = "Host Nucleus",
            definition = "Multi-stage intracellular cycle spanning attachment, penetration, uncoating, nuclear transcription, cytoplasmic translation, DNA replication, assembly, maturation, and release.",
            detailsTitle = "Compartmentalization",
            details = listOf(
                "Transcription & DNA synthesis occur in the host nucleus (except Poxviruses)",
                "Viral mRNA is translated on cytoplasmic host ribosomes",
                "Some viruses require viral proteases during maturation before lysis/budding"
            ),
            slideRef = 9
        ),
        KeyTerm(
            id = "dna_inclusions",
            module = CourseModule.DNA_VIRUSES,
            term = "Cytopathic Effects & Inclusion Bodies",
            badge = "Histology Markers",
            definition = "Characteristic microscopic host-cell changes induced by DNA viruses during culture or tissue biopsy, such as CMV 'Owl's eye' nuclear inclusions and VZV giant cells.",
            detailsTitle = "Key Diagnostic Hallmarks",
            details = listOf(
                "CMV: enlarged cytomegalic cells + basophilic 'Owl's eye' intranuclear inclusions",
                "VZV: multinucleated giant cells seen on Tzanck smear"
            ),
            slideRef = 17
        )
    )

    val classificationGroups = listOf(
        LabClassificationGroup(
            id = "dna_site_replication",
            module = CourseModule.DNA_VIRUSES,
            title = "Genome Geometry & Replication Site",
            badge = "Nucleus vs Cytoplasm",
            description = "Architectural and intracellular replication distinctions across DNA virus families.",
            items = listOf(
                "Linear dsDNA: Adenoviruses, Herpesviruses (CMV, EBV, VZV), Poxviruses (Variola)",
                "Circular dsDNA: Papillomaviruses (HPV)",
                "Nuclear replication: Herpesviridae, Adenoviridae, Papillomaviridae",
                "Cytoplasmic replication exception: Poxviridae (Variola)"
            ),
            slideRef = 7
        ),
        LabClassificationGroup(
            id = "dna_replication_steps",
            module = CourseModule.DNA_VIRUSES,
            title = "DNA Virus Replication Sequence",
            badge = "9 Steps",
            description = "From receptor binding to infectious progeny exit.",
            items = listOf(
                "1. Attachment -> 2. Penetration -> 3. Uncoating",
                "4. Transcription (nuclear mRNA) -> 5. Translation (cytoplasmic ribosomes) -> 6. DNA Replication",
                "7. Assembly -> 8. Maturation (viral proteases) -> 9. Release (lysis or budding)"
            ),
            slideRef = 10
        )
    )

    val bacterialProfiles = listOf(
        BacterialProfile(
            id = "dna_cmv",
            module = CourseModule.DNA_VIRUSES,
            species = "Cytomegalovirus (CMV)",
            groupLabel = "Herpesviridae • dsDNA",
            stainAndMorphology = "Enveloped icosahedral dsDNA; produces 'Owl's eye' nuclear inclusions",
            keyCharacteristics = listOf("Transmitted sexually, via transplant, transfusion, saliva, breast milk, or congenitally"),
            diseases = listOf("Retinitis & enteritis in AIDS", "Pneumonia & hepatitis in immunocompromised", "Congenital inclusion disease (microcephaly, hearing loss)", "CMV mononucleosis"),
            specimens = listOf("Urine & saliva (congenital)", "Blood, CSF, BAL fluid", "Tissue biopsy", "Vitreous/aqueous fluid"),
            diagnosticTechniques = listOf("PCR & serology", "Viral cell culture (CPE)", "Histology ('Owl's eye' inclusions)"),
            drugsOfChoice = listOf("Ganciclovir", "Valganciclovir", "Cidofovir"),
            slideRef = 13
        ),
        BacterialProfile(
            id = "dna_ebv",
            module = CourseModule.DNA_VIRUSES,
            species = "Epstein-Barr Virus (EBV)",
            groupLabel = "Herpesviridae • Oncogenic",
            stainAndMorphology = "Enveloped icosahedral linear dsDNA herpesvirus",
            keyCharacteristics = listOf("Transmitted mainly via saliva/oral secretions, blood transfusion, and organ transplant"),
            diseases = listOf("Burkitt's lymphoma (face & jaw tumor in East African children)", "Infectious mononucleosis"),
            specimens = listOf("Tumor aspirates", "Whole blood for Full Blood Picture (FBP)"),
            diagnosticTechniques = listOf("Tumor aspirate evaluation", "Full Blood Picture (FBP)"),
            drugsOfChoice = listOf("Supportive care (no effective specific antiviral drug available)"),
            slideRef = 19
        ),
        BacterialProfile(
            id = "dna_vzv",
            module = CourseModule.DNA_VIRUSES,
            species = "Varicella-Zoster Virus (VZV)",
            groupLabel = "Herpesviridae • Latent",
            stainAndMorphology = "Enveloped icosahedral dsDNA; CPE includes clumping, inclusions & lysis",
            keyCharacteristics = listOf("Inhalation transmission; establishes lifelong latency in sensory nerve ganglia"),
            diseases = listOf("Chickenpox (Varicella) in primary infection", "Shingles (Herpes Zoster) upon reactivation"),
            specimens = listOf("Vesicle fluid", "Scrapings from vesicle base", "Skin biopsy"),
            diagnosticTechniques = listOf("Tzanck smear (multinucleated giant cells)", "Serology (antigen/viral DNA detection)"),
            drugsOfChoice = listOf("Varicella & Shingles preventive vaccines", "Symptomatic & clinical management"),
            slideRef = 23
        ),
        BacterialProfile(
            id = "dna_adeno",
            module = CourseModule.DNA_VIRUSES,
            species = "Adenovirus",
            groupLabel = "Adenoviridae • Naked",
            stainAndMorphology = "Non-enveloped icosahedral linear dsDNA virus",
            keyCharacteristics = listOf("Environmentally stable capsid; contagious respiratory and mucosal spread"),
            diseases = listOf("Respiratory tract infections", "Conjunctivitis / eye infection", "Gastrointestinal infections", "UTI", "Myocarditis"),
            specimens = listOf("Usually clinical diagnosis (swabs/stool if tested)"),
            diagnosticTechniques = listOf("Clinical signs & symptoms (lab testing rarely required)"),
            drugsOfChoice = listOf("Supportive care (most infections resolve without specific treatment)"),
            slideRef = 28
        ),
        BacterialProfile(
            id = "dna_variola",
            module = CourseModule.DNA_VIRUSES,
            species = "Variola Virus (Smallpox)",
            groupLabel = "Poxviridae • Cytoplasmic",
            stainAndMorphology = "Enveloped complex brick-shaped dsDNA replicating in host cytoplasm",
            keyCharacteristics = listOf("Transmitted via airborne inhalation or direct contact with lesions/fomites"),
            diseases = listOf("Smallpox (generalized vesicular-pustular rash)"),
            specimens = listOf("Serum / blood", "Lesion fluid/crusts"),
            diagnosticTechniques = listOf("Serology", "ELISA"),
            drugsOfChoice = listOf("Cidofovir (IV)", "Brincidofovir"),
            slideRef = 30
        ),
        BacterialProfile(
            id = "dna_hpv",
            module = CourseModule.DNA_VIRUSES,
            species = "Human Papillomavirus (HPV)",
            groupLabel = "Papillomaviridae • Circular",
            stainAndMorphology = "Non-enveloped icosahedral circular dsDNA virus",
            keyCharacteristics = listOf("Sexually and contact transmitted; most common STI globally"),
            diseases = listOf("Cutaneous warts", "Genital warts (condylomata)"),
            specimens = listOf("Clinical inspection / lesion biopsy"),
            diagnosticTechniques = listOf("Clinical examination of wart morphology"),
            drugsOfChoice = listOf("Trichloroacetic acid (topical)", "Cryotherapy (liquid nitrogen)", "Electrocautery", "Surgical excision"),
            slideRef = 34
        )
    )

    val questions = listOf(
        DocumentQuestion(
            id = "dna_q1",
            module = CourseModule.DNA_VIRUSES,
            number = 1,
            question = "List five diseases caused by DNA viruses covered in this lecture.",
            slideRef = 12,
            keyPoints = listOf(
                "CMV retinitis/congenital inclusion disease, EBV Burkitt's lymphoma/infectious mononucleosis, VZV chickenpox & shingles, Smallpox (Variola), and HPV genital/skin warts."
            )
        ),
        DocumentQuestion(
            id = "dna_q2",
            module = CourseModule.DNA_VIRUSES,
            number = 2,
            question = "Mention two laboratory diagnostic methods and key findings for Cytomegalovirus (CMV).",
            slideRef = 16,
            keyPoints = listOf(
                "PCR or viral culture of urine, saliva, blood, CSF, or BAL fluid.",
                "Tissue histology/cell culture showing enlarged cytomegalic cells and 'Owl's eye' nuclear inclusion bodies."
            )
        ),
        DocumentQuestion(
            id = "dna_q3",
            module = CourseModule.DNA_VIRUSES,
            number = 3,
            question = "Mention two procedures used in the management of HPV genital warts.",
            slideRef = 41,
            keyPoints = listOf(
                "Cryotherapy (liquid nitrogen) and Electrocautery.",
                "Also topical Trichloroacetic acid and Surgical excision (scalpel/scissors/curette)."
            )
        ),
        DocumentQuestion(
            id = "dna_q4",
            module = CourseModule.DNA_VIRUSES,
            number = 4,
            question = "What is the primary mode of transmission for Human Papillomavirus (HPV)?",
            slideRef = 34,
            keyPoints = listOf(
                "Sexual contact (making genital warts the most common STI globally) and direct skin-to-skin/mucosal contact."
            )
        )
    )

    val quizItems = listOf(
        QuizItem(
            id = "dna_quiz1",
            module = CourseModule.DNA_VIRUSES,
            question = "Which DNA virus family replicates in the host cell cytoplasm rather than the nucleus?",
            options = listOf("Herpesviridae", "Adenoviridae", "Poxviridae (Variola)", "Papillomaviridae"),
            correctIndex = 2,
            explanation = "Most DNA viruses replicate in the nucleus, but Poxviruses (e.g., Variola virus) replicate in the cytoplasm.",
            slideRef = 7
        ),
        QuizItem(
            id = "dna_quiz2",
            module = CourseModule.DNA_VIRUSES,
            question = "Which histologic finding is classic for Cytomegalovirus (CMV) infection?",
            options = listOf("Owl's eye nuclear inclusions", "Acid-fast beaded rods", "Gram-negative diplococci", "Pseudohyphae"),
            correctIndex = 0,
            explanation = "CMV causes markedly enlarged host cells containing prominent 'Owl's eye' intranuclear inclusion bodies.",
            slideRef = 17
        ),
        QuizItem(
            id = "dna_quiz3",
            module = CourseModule.DNA_VIRUSES,
            question = "Epstein-Barr Virus (EBV) is associated with Infectious Mononucleosis and which regional childhood malignancy?",
            options = listOf("Burkitt's lymphoma", "Kaposi sarcoma", "Hepatocellular carcinoma", "Squamous papilloma"),
            correctIndex = 0,
            explanation = "EBV causes Infectious mononucleosis and Burkitt's lymphoma (prominent jaw/facial tumor in East African children).",
            slideRef = 19
        ),
        QuizItem(
            id = "dna_quiz4",
            module = CourseModule.DNA_VIRUSES,
            question = "Shingles (Herpes Zoster) develops when Varicella-Zoster Virus:",
            options = listOf("Enters via fecal-oral contamination", "Reactivates from latency in sensory nerve ganglia", "Co-infects with a defective helper virus", "Mutates into Variola"),
            correctIndex = 1,
            explanation = "After childhood chickenpox, latent VZV in sensory nerve ganglia can reactivate later in life as painful dermatomal shingles.",
            slideRef = 25
        ),
        QuizItem(
            id = "dna_quiz5",
            module = CourseModule.DNA_VIRUSES,
            question = "Which set includes approved procedural/topical options for HPV genital warts?",
            options = listOf("Trichloroacetic acid, Cryotherapy, Electrocautery, Surgery", "Ganciclovir and Valganciclovir", "Dapsone and Clofazimine", "Nystatin and Fluconazole"),
            correctIndex = 0,
            explanation = "HPV genital warts are managed using trichloroacetic acid, liquid-nitrogen cryotherapy, electrocautery, or surgical removal.",
            slideRef = 41
        )
    )
}
