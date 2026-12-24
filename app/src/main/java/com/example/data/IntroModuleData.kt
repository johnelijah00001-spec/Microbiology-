package com.example.data

object IntroModuleData {

    val learningObjectives: List<String> = listOf(
        "Define Microbiology, Virology, Normal flora (microbiota), Mycology, and Pathogens",
        "Explain Koch's postulates",
        "Identify normal flora found in different body parts",
        "Explain the importance of normal flora"
    )

    val slides: List<DocumentSlideSummary> = listOf(
        DocumentSlideSummary(
            pageNumber = 1,
            title = "Concepts of microbiology in detecting cause of diseases",
            category = SlideCategory.INTRODUCTION,
            highlights = listOf("Authors: Mr. Vianey and Dr. Anisia")
        ),
        DocumentSlideSummary(
            pageNumber = 2,
            title = "Learning objectives",
            category = SlideCategory.INTRODUCTION,
            highlights = learningObjectives
        ),
        DocumentSlideSummary(
            pageNumber = 3,
            title = "Definition of terms: Microbiology",
            category = SlideCategory.DEFINITIONS,
            highlights = listOf(
                "Study of microscopic organisms (microbes): bacteria, viruses, fungi, protozoa, and algae",
                "Scope: structure, function, classification, reproduction, and interaction with humans, animals, plants, and environment"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 4,
            title = "Definitions of terms: Mycology",
            category = SlideCategory.DEFINITIONS,
            highlights = listOf(
                "Branch of microbiology dealing specifically with fungi",
                "Includes yeasts, molds, and mushrooms",
                "Beneficial (Penicillium) vs disease-causing (Candida albicans)"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 5,
            title = "Definitions: Normal Flora",
            category = SlideCategory.DEFINITIONS,
            highlights = listOf(
                "Microorganisms naturally living on or inside the human body without causing disease",
                "Roles: help in digestion, protect against harmful microbes, support immune function"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 6,
            title = "Definitions: Pathogens",
            category = SlideCategory.DEFINITIONS,
            highlights = listOf(
                "Microorganisms that cause disease (bacteria, viruses, fungi, parasites)",
                "Examples: Mycobacterium tuberculosis, Influenza virus, Plasmodium species"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 7,
            title = "Koch's postulates — Historical Background",
            category = SlideCategory.KOCH,
            highlights = listOf(
                "Heinrich Hermann Robert Koch (1843–1910), German physician & pioneering microbiologist",
                "Developed solid culture media (agar) and bacterial staining methods"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 8,
            title = "Koch's Postulates — The Four Criteria",
            category = SlideCategory.KOCH,
            highlights = listOf(
                "Formulated in the 1880s to establish causal link between microbe and disease",
                "1. Presence of microorganism  2. Isolation  3. Causation  4. Re-isolation"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 9,
            title = "Significance and Limitations — Importance",
            category = SlideCategory.KOCH,
            highlights = listOf(
                "First scientific method linking specific microbes to specific diseases",
                "Revolutionized infectious disease diagnosis & laid groundwork for germ theory"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 10,
            title = "Limitations of Koch's Postulates",
            category = SlideCategory.KOCH,
            highlights = listOf(
                "Not all pathogens can be cultured in the lab (viruses, M. leprae, T. pallidum)",
                "Polymicrobial diseases & microbial imbalances",
                "Asymptomatic carriers harbor pathogens without symptoms"
            )
        ),
        DocumentSlideSummary(
            pageNumber = 11,
            title = "Questions",
            category = SlideCategory.ASSESSMENT,
            highlights = listOf(
                "Explain Koch's postulates",
                "Write down two limitations of Koch's postulates",
                "What is a bacteria?",
                "Define a pathogen, agent, vector, and a host"
            )
        )
    )

    val keyTerms: List<KeyTerm> = listOf(
        KeyTerm(
            id = "intro_microbiology",
            module = CourseModule.INTRO_DISEASE,
            term = "Microbiology",
            badge = "Core Discipline",
            definition = "The study of microscopic organisms (microbes), which includes bacteria, viruses, fungi, protozoa, and algae.",
            detailsTitle = "Scope of Study",
            details = listOf(
                "Covers microbial structure, function, classification, and reproduction",
                "Examines how microbes interact with humans, animals, plants, and the environment"
            ),
            examples = listOf("Bacteria", "Viruses", "Fungi", "Protozoa", "Algae"),
            slideRef = 3
        ),
        KeyTerm(
            id = "intro_mycology",
            module = CourseModule.INTRO_DISEASE,
            term = "Mycology",
            badge = "Branch of Microbiology",
            definition = "A branch of microbiology that deals specifically with fungi.",
            detailsTitle = "Includes & Importance",
            details = listOf(
                "Includes yeasts, molds, and mushrooms",
                "Beneficial fungi: Penicillium (produces the antibiotic penicillin)",
                "Disease-causing fungi: Candida albicans (causes yeast infections)"
            ),
            examples = listOf("Penicillium (beneficial)", "Candida albicans (pathogenic)"),
            slideRef = 4
        ),
        KeyTerm(
            id = "intro_normal_flora",
            module = CourseModule.INTRO_DISEASE,
            term = "Normal Flora (Microbiota)",
            badge = "Symbiotic Microbes",
            definition = "Microorganisms (mostly bacteria, but also fungi and viruses) that naturally live on or inside the human body without causing disease.",
            detailsTitle = "Biological Roles",
            details = listOf(
                "Help in digestion",
                "Protect against harmful microbes",
                "Support immune function"
            ),
            examples = listOf("Commensal bacteria", "Resident fungi", "Non-pathogenic viruses"),
            slideRef = 5
        ),
        KeyTerm(
            id = "intro_pathogens",
            module = CourseModule.INTRO_DISEASE,
            term = "Pathogens",
            badge = "Disease Agents",
            definition = "Microorganisms that cause disease.",
            detailsTitle = "Major Types & Examples",
            details = listOf(
                "Types: Bacteria, viruses, fungi, and parasites",
                "Mycobacterium tuberculosis → causes tuberculosis",
                "Influenza virus → causes flu",
                "Plasmodium species → cause malaria"
            ),
            examples = listOf("M. tuberculosis", "Influenza virus", "Plasmodium spp."),
            slideRef = 6
        )
    )

    val kochTechniques: List<String> = listOf(
        "Solid culture media (using agar)",
        "Staining methods for bacteria"
    )

    val kochPostulates: List<KochPostulate> = listOf(
        KochPostulate(
            number = 1,
            keyword = "Presence of microorganism",
            statement = "The microorganism must be found in all organisms suffering from the disease, but not in healthy individuals.",
            labAction = "Compare clinical specimens from diseased patients versus healthy controls under microscopy."
        ),
        KochPostulate(
            number = 2,
            keyword = "Isolation",
            statement = "The microorganism must be isolated from a diseased organism and grown in pure culture.",
            labAction = "Culture the suspect microbe on solid agar media to obtain an isolated, pure colony."
        ),
        KochPostulate(
            number = 3,
            keyword = "Causation",
            statement = "The cultured microorganism should cause disease when introduced into a healthy organism.",
            labAction = "Inoculate a susceptible healthy host with the pure culture and observe the specific disease."
        ),
        KochPostulate(
            number = 4,
            keyword = "Re-isolation",
            statement = "The microorganism must be re-isolated from the experimentally infected host and identified as being identical to the original specific causative agent.",
            labAction = "Recover the agent from the newly diseased host and confirm identity via staining and culture."
        )
    )

    val kochImportance: List<String> = listOf(
        "Provided the first scientific method to link specific microbes to specific diseases.",
        "Revolutionized the diagnosis and study of infectious diseases.",
        "Laid the groundwork for the germ theory of disease."
    )

    val kochLimitations: List<KochLimitation> = listOf(
        KochLimitation(
            id = "unculturable",
            title = "Unculturable Pathogens",
            description = "Not all pathogens can be cultured in the lab on artificial media.",
            examples = listOf(
                "Viruses (require living host cells to replicate)",
                "Mycobacterium leprae",
                "Treponema pallidum"
            )
        ),
        KochLimitation(
            id = "polymicrobial",
            title = "Multiple Organisms & Imbalances",
            description = "Some diseases are caused by multiple organisms acting together or by microbial imbalances rather than a single isolated microbe.",
            examples = listOf("Polymicrobial infections", "Microbiota dysbiosis")
        ),
        KochLimitation(
            id = "carriers",
            title = "Asymptomatic Carriers",
            description = "Asymptomatic carriers can harbor pathogens without showing any disease symptoms, contradicting Postulate 1.",
            examples = listOf("Healthy individuals carrying infectious agents")
        )
    )

    val questions: List<DocumentQuestion> = listOf(
        DocumentQuestion(
            id = "intro_q1",
            module = CourseModule.INTRO_DISEASE,
            number = 1,
            question = "Explain the Koch's postulates",
            slideRef = 11,
            keyPoints = listOf(
                "1. Presence: Microorganism is found in all diseased organisms, not in healthy ones.",
                "2. Isolation: Microorganism is isolated from the diseased host and grown in pure culture.",
                "3. Causation: Cultured microorganism causes the same disease when introduced into a healthy host.",
                "4. Re-isolation: Identical microorganism is re-isolated from the experimentally infected host."
            )
        ),
        DocumentQuestion(
            id = "intro_q2",
            module = CourseModule.INTRO_DISEASE,
            number = 2,
            question = "Write down two limitations of Koch's postulates",
            slideRef = 11,
            keyPoints = listOf(
                "Not all pathogens can be grown in pure lab culture (e.g., viruses need host cells; M. leprae and T. pallidum).",
                "Asymptomatic carriers harbor pathogens without disease symptoms (and some diseases involve multiple microbes or imbalances)."
            )
        ),
        DocumentQuestion(
            id = "intro_q3",
            module = CourseModule.INTRO_DISEASE,
            number = 3,
            question = "What is a bacteria ?",
            slideRef = 11,
            keyPoints = listOf(
                "Single-celled microscopic organisms (microbes) studied in microbiology.",
                "They make up the majority of human normal flora (supporting digestion and immunity), while pathogenic bacteria such as Mycobacterium tuberculosis cause disease."
            )
        ),
        DocumentQuestion(
            id = "intro_q4",
            module = CourseModule.INTRO_DISEASE,
            number = 4,
            question = "Define a pathogen, agent, vector and a host",
            slideRef = 11,
            keyPoints = listOf(
                "Pathogen: A microorganism (bacteria, virus, fungus, or parasite) that causes disease.",
                "Agent (Causative Agent): The specific biological microorganism responsible for causing a particular disease.",
                "Vector: A living organism (such as a mosquito carrying Plasmodium) that transmits a pathogen from one host to another.",
                "Host: A human, animal, or living organism that harbors or is infected by a microorganism."
            )
        )
    )

    val quizItems: List<QuizItem> = listOf(
        QuizItem(
            id = "intro_quiz_1",
            module = CourseModule.INTRO_DISEASE,
            question = "Which branch of microbiology deals specifically with fungi such as yeasts, molds, and mushrooms?",
            options = listOf("Virology", "Mycology", "Bacteriology", "Parasitology"),
            correctIndex = 1,
            explanation = "Mycology is the branch of microbiology focused on fungi, including beneficial Penicillium and pathogenic Candida albicans.",
            slideRef = 4
        ),
        QuizItem(
            id = "intro_quiz_2",
            module = CourseModule.INTRO_DISEASE,
            question = "Which of the following is NOT listed as a role of normal flora in the human body?",
            options = listOf(
                "Helping in digestion",
                "Protecting against harmful microbes",
                "Producing penicillin inside human blood",
                "Supporting immune function"
            ),
            correctIndex = 2,
            explanation = "Normal flora help in digestion, protect against harmful microbes, and support immune function.",
            slideRef = 5
        ),
        QuizItem(
            id = "intro_quiz_3",
            module = CourseModule.INTRO_DISEASE,
            question = "Which laboratory technique did Robert Koch develop to help isolate bacteria?",
            options = listOf(
                "Electron microscopy",
                "PCR amplification",
                "Solid culture media using agar & staining methods",
                "Antibiotic susceptibility discs"
            ),
            correctIndex = 2,
            explanation = "Heinrich Hermann Robert Koch (1843–1910) developed solid culture media using agar and bacterial staining methods.",
            slideRef = 7
        ),
        QuizItem(
            id = "intro_quiz_4",
            module = CourseModule.INTRO_DISEASE,
            question = "In Koch's third postulate (Causation), what must happen?",
            options = listOf(
                "The microbe is found in healthy individuals",
                "The cultured microbe causes disease when introduced into a healthy organism",
                "The microbe is stained with dye only",
                "The host shows no symptoms"
            ),
            correctIndex = 1,
            explanation = "Postulate 3 states that the cultured microorganism should cause disease when introduced into a healthy organism.",
            slideRef = 8
        ),
        QuizItem(
            id = "intro_quiz_5",
            module = CourseModule.INTRO_DISEASE,
            question = "Why can viruses NOT satisfy Koch's second postulate using standard agar plates?",
            options = listOf(
                "They are too large to fit on agar",
                "They only infect mushrooms",
                "They require living host cells and cannot be cultured alone on cell-free media",
                "They never cause human disease"
            ),
            correctIndex = 2,
            explanation = "Slide 10 notes that not all pathogens can be cultured in the lab: viruses require host cells, alongside fastidious bacteria like M. leprae and T. pallidum.",
            slideRef = 10
        )
    )
}
