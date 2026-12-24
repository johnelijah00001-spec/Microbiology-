package com.example.data

import androidx.compose.runtime.Immutable

@Immutable
enum class CourseModule(
    val order: Int,
    val shortTitle: String,
    val chipLabel: String,
    val title: String,
    val subtitle: String,
    val assetFileName: String,
    val defaultSlideCount: Int
) {
    INTRO_DISEASE(
        order = 1,
        shortTitle = "Concepts & Koch",
        chipLabel = "1. Intro",
        title = "Concepts of microbiology in detecting cause of diseases",
        subtitle = "Foundations, Normal Flora & Koch's Postulates",
        assetFileName = "introduction_to_microbiology.pdf",
        defaultSlideCount = 11
    ),
    GRAM_NEGATIVE(
        order = 2,
        shortTitle = "Gram-Negative",
        chipLabel = "2. Gram (-)",
        title = "Concepts on Gram Negative Bacteria",
        subtitle = "Gram-Negative Cocci, Enteric & Zoonotic Bacilli",
        assetFileName = "gram_negative_bacteria.pdf",
        defaultSlideCount = 39
    ),
    GRAM_POSITIVE(
        order = 3,
        shortTitle = "Gram-Positive",
        chipLabel = "3. Gram (+)",
        title = "Gram Positive Bacteria of Medical Importance",
        subtitle = "Cell Wall, Staphylococci, Streptococci & Spore Formers",
        assetFileName = "gram_positive_bacteria.pdf",
        defaultSlideCount = 47
    ),
    MYCOBACTERIA_SPIROCHAETES(
        order = 4,
        shortTitle = "AFB & Spirochaetes",
        chipLabel = "4. AFB & Spiro",
        title = "Mycobacteria and Spirochaetes Bacteria",
        subtitle = "Acid-Fast Bacilli, Spiral Bacteria, TB, Leprosy & Syphilis",
        assetFileName = "mycobacteria_and_spirochaetes.pdf",
        defaultSlideCount = 31
    ),
    INTRO_VIROLOGY(
        order = 5,
        shortTitle = "Intro to Virology",
        chipLabel = "5. Virology",
        title = "Introduction to Virology",
        subtitle = "Viral Structure, Symmetry, Genomes, Oncology & Replication",
        assetFileName = "introduction_to_virology.pdf",
        defaultSlideCount = 45
    ),
    INTRO_MYCOLOGY(
        order = 6,
        shortTitle = "Intro to Mycology",
        chipLabel = "6. Mycology",
        title = "Introduction to Mycology (Concepts About Fungi)",
        subtitle = "Yeasts, Molds, Phyla, Mycoses, Lab Preps & Antifungals",
        assetFileName = "introduction_to_mycology.pdf",
        defaultSlideCount = 35
    ),
    DNA_VIRUSES(
        order = 7,
        shortTitle = "DNA Viruses",
        chipLabel = "7. DNA Viruses",
        title = "DNA Viruses of Medical Importance",
        subtitle = "CMV, EBV, VZV, Adenovirus, Variola & HPV Profiles",
        assetFileName = "dna_viruses.pdf",
        defaultSlideCount = 42
    ),
    RNA_VIRUSES(
        order = 8,
        shortTitle = "RNA Viruses",
        chipLabel = "8. RNA Viruses",
        title = "RNA Viruses of Medical Importance",
        subtitle = "+/-ssRNA, Mutation, HIV Cycle, Arboviruses & PCR/ELISA",
        assetFileName = "rna_viruses.pdf",
        defaultSlideCount = 29
    ),
    NORMAL_FLORA(
        order = 9,
        shortTitle = "Normal Flora",
        chipLabel = "9. Normal Flora",
        title = "Normal Flora and Pathogens (Session 1A)",
        subtitle = "Body-Site Microbiota, Sterile Sites, Benefits & Virulence",
        assetFileName = "normal_flora_and_pathogens.pdf",
        defaultSlideCount = 35
    ),
    BACTERIA_STRUCTURE(
        order = 10,
        shortTitle = "Cell Structure",
        chipLabel = "10. Cell Structure",
        title = "Bacteria Cell Structure and Classification (Session 1B)",
        subtitle = "Prokaryote vs Eukaryote, Organelles, Gram/Biochem & Flagella",
        assetFileName = "bacteria_cell_structure.pdf",
        defaultSlideCount = 55
    ),
    INTRO_PARASITOLOGY(
        order = 11,
        shortTitle = "Parasitology",
        chipLabel = "11. Parasitology",
        title = "Concepts of Parasites in Detecting Cause of Diseases",
        subtitle = "Symbiosis, Host & Vector Types, Helminthes, Protozoa & Entomology",
        assetFileName = "introduction_to_parasitology.pdf",
        defaultSlideCount = 30
    ),
    BLOOD_TREMATODES(
        order = 12,
        shortTitle = "Schistosomes",
        chipLabel = "12. Schistosomes",
        title = "Blood Trematodes – Schistosomes",
        subtitle = "S. haematobium, S. mansoni, S. japonicum, Snails & Praziquantel",
        assetFileName = "blood_trematodes_schistosomes.pdf",
        defaultSlideCount = 49
    )
}

enum class SlideCategory(val label: String) {
    INTRODUCTION("Introduction"),
    DEFINITIONS("Key Terms"),
    KOCH("Koch's Postulates"),
    STRUCTURE("Structure & Envelope"),
    CLASSIFICATION("Classification"),
    COCCI("Cocci"),
    BACILLI("Bacilli"),
    ZOONOTIC("Zoonotic & Fastidious"),
    SPORE_FORMERS("Spore-Forming Rods"),
    DISEASES("Diseases & Syndromes"),
    DIAGNOSTICS("Specimens & Lab Tests"),
    REPLICATION("Replication & Transmission"),
    TREATMENT("Drugs & Management"),
    CLINICAL("Clinical Images"),
    ASSESSMENT("Questions & Summary")
}

@Immutable
data class DocumentSlideSummary(
    val pageNumber: Int,
    val title: String,
    val category: SlideCategory,
    val highlights: List<String>
)

@Immutable
data class KeyTerm(
    val id: String,
    val module: CourseModule,
    val term: String,
    val badge: String,
    val definition: String,
    val detailsTitle: String,
    val details: List<String>,
    val examples: List<String> = emptyList(),
    val slideRef: Int
)

@Immutable
data class KochPostulate(
    val number: Int,
    val keyword: String,
    val statement: String,
    val labAction: String
)

@Immutable
data class KochLimitation(
    val id: String,
    val title: String,
    val description: String,
    val examples: List<String>
)

@Immutable
data class LabClassificationGroup(
    val id: String,
    val module: CourseModule,
    val title: String,
    val badge: String,
    val description: String,
    val items: List<String>,
    val slideRef: Int
)

@Immutable
data class BacterialProfile(
    val id: String,
    val module: CourseModule,
    val species: String,
    val groupLabel: String,
    val stainAndMorphology: String,
    val keyCharacteristics: List<String>,
    val diseases: List<String>,
    val specimens: List<String>,
    val diagnosticTechniques: List<String>,
    val drugsOfChoice: List<String>,
    val slideRef: Int
)

@Immutable
data class DocumentQuestion(
    val id: String,
    val module: CourseModule,
    val number: Int,
    val question: String,
    val slideRef: Int,
    val keyPoints: List<String>
)

@Immutable
data class QuizItem(
    val id: String,
    val module: CourseModule,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val slideRef: Int
)
