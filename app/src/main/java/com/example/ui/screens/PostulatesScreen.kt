package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BacterialProfile
import com.example.data.CourseModule
import com.example.data.KochLimitation
import com.example.data.KochPostulate
import com.example.data.LabClassificationGroup
import com.example.data.MicrobiologyRepository
import com.example.ui.MicrobiologyUiState
import com.example.ui.components.ModuleSelectorBar

@Composable
fun PostulatesScreen(
    uiState: MicrobiologyUiState,
    onSelectModule: (CourseModule) -> Unit,
    onTogglePostulate: (Int) -> Unit,
    onOpenSlide: (Int) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState()
) {
    val completedCount = uiState.checkedPostulates.size
    val progress = completedCount / uiState.postulates.size.toFloat().coerceAtLeast(1f)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "postulates_module_selector", contentType = "module_selector") {
                ModuleSelectorBar(
                    selectedModule = uiState.selectedModule,
                    onSelectModule = onSelectModule
                )
            }

            if (uiState.selectedModule == CourseModule.INTRO_DISEASE) {
                item(key = "postulates_koch_card", contentType = "koch_card") {
                    RobertKochCard(onOpenSlide7 = { onOpenSlide(7) })
                }

                item(key = "postulates_header", contentType = "section_header") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "The Four Postulates (1880s)",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "Tap each step to track your mastery",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable { onOpenSlide(8) },
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = "SLIDE 8 • $completedCount/4",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                }

                items(
                    items = uiState.postulates,
                    key = { it.number },
                    contentType = { "postulate_step" }
                ) { postulate ->
                    val onToggle = remember(postulate.number, onTogglePostulate) {
                        { onTogglePostulate(postulate.number) }
                    }
                    PostulateStepCard(
                        postulate = postulate,
                        isChecked = postulate.number in uiState.checkedPostulates,
                        onClick = onToggle
                    )
                }

                item(key = "postulates_significance", contentType = "significance_card") {
                    SignificanceCard(onOpenSlide9 = { onOpenSlide(9) })
                }

                item(key = "postulates_limitations_header", contentType = "section_header") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Limitations",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { onOpenSlide(10) },
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = "SLIDE 10",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                items(
                    items = uiState.limitations,
                    key = { it.id },
                    contentType = { "limitation_card" }
                ) { limitation ->
                    LimitationCard(limitation = limitation)
                }
            } else {
                item(key = "postulates_lab_banner", contentType = "lab_banner") {
                    ModuleLabBanner(
                        module = uiState.selectedModule,
                        onOpenSlide = onOpenSlide
                    )
                }

                if (uiState.classifications.isNotEmpty()) {
                    item(key = "postulates_classifications_header", contentType = "section_header") {
                        Text(
                            text = when (uiState.selectedModule) {
                                CourseModule.GRAM_NEGATIVE -> "System & Reservoir Classification"
                                CourseModule.GRAM_POSITIVE -> "Diagnostic & Structural Frameworks"
                                CourseModule.MYCOBACTERIA_SPIROCHAETES -> "Staining Failure & Lab Assays"
                                CourseModule.INTRO_VIROLOGY -> "Symmetry, Genomes & Replication"
                                CourseModule.INTRO_MYCOLOGY -> "Phyla, Clinical Sites & Diagnostics"
                                CourseModule.DNA_VIRUSES -> "Genome Layout & Replication Cycle"
                                CourseModule.RNA_VIRUSES -> "Transmission, Retroviral Cycle & Lab Dx"
                                CourseModule.NORMAL_FLORA -> "Body-Site Microbiota & Pathogen Classes"
                                CourseModule.BACTERIA_STRUCTURE -> "Cell Organelles & 7 Classification Criteria"
                                CourseModule.INTRO_PARASITOLOGY -> "Helminthes, Protozoa & Medical Entomology"
                                CourseModule.BLOOD_TREMATODES -> "Species, Snail Hosts & Diagnostic Assays"
                                CourseModule.INTRO_DISEASE -> "Course Frameworks"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    items(
                        items = uiState.classifications,
                        key = { it.id },
                        contentType = { "classification_group" }
                    ) { group ->
                        val onOpenGroupSlide = remember(group.id, group.slideRef, onOpenSlide) {
                            { onOpenSlide(group.slideRef) }
                        }
                        ClassificationGroupCard(
                            group = group,
                            onOpenSlide = onOpenGroupSlide
                        )
                    }
                }

                if (uiState.bacteriaProfiles.isNotEmpty()) {
                    item(key = "postulates_profiles_header", contentType = "section_header") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Clinical Reference Profiles",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "${uiState.bacteriaProfiles.size} profiles",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    items(
                        items = uiState.bacteriaProfiles,
                        key = { it.id },
                        contentType = { "organism_profile" }
                    ) { profile ->
                        val onOpenProfileSlide = remember(profile.id, profile.slideRef, onOpenSlide) {
                            { onOpenSlide(profile.slideRef) }
                        }
                        BacterialProfileCard(
                            profile = profile,
                            onOpenSlide = onOpenProfileSlide
                        )
                    }
                }
            }

            item(key = "postulates_bottom_spacer", contentType = "spacer") {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

private data class LabBannerSpec(
    val headline: String,
    val summary: String,
    val slideRef: Int,
    val useTertiary: Boolean,
    val usePrimary: Boolean = false
)

@Composable
private fun ModuleLabBanner(
    module: CourseModule,
    onOpenSlide: (Int) -> Unit
) {
    val spec = when (module) {
        CourseModule.GRAM_NEGATIVE -> LabBannerSpec(
            headline = "Gram-Negative Staining Principle (Red / Pink)",
            summary = "Bacteria lose the primary stain and appear red after taking a counterstain (dilute carbolfuchsin, safranin, or neutral red).",
            slideRef = 3,
            useTertiary = true
        )
        CourseModule.GRAM_POSITIVE -> LabBannerSpec(
            headline = "Gram-Positive Staining Principle (Blue / Violet)",
            summary = "Thick peptidoglycan (with teichoic & lipoteichoic acids) retains crystal violet, gentian violet, or methyl violet.",
            slideRef = 3,
            useTertiary = false
        )
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> LabBannerSpec(
            headline = "Acid-Fast (ZN) & Spirochaete Microscopy",
            summary = "Mycobacteria have a waxy mycolic-acid wall requiring Ziehl-Neelsen or auramine staining; spirochaetes are too slender for Gram stain and need dark-field, silver, or Giemsa.",
            slideRef = 8,
            useTertiary = false,
            usePrimary = true
        )
        CourseModule.INTRO_VIROLOGY -> LabBannerSpec(
            headline = "Capsid Symmetry & Viral Genome Structure",
            summary = "Akaryotic particles (20–300 nm) carrying DNA or RNA (~75% RNA) inside helical, icosahedral, or complex capsids with optional glycoprotein envelopes.",
            slideRef = 7,
            useTertiary = false
        )
        CourseModule.INTRO_MYCOLOGY -> LabBannerSpec(
            headline = "Chitin Cell Wall, 10% KOH & India Ink Preps",
            summary = "Eukaryotic yeasts and filamentous molds (mycelium) evaluated by 10% KOH wet mounts, germ tube tests, fluorescent microscopy, and India ink for Cryptococcus capsules.",
            slideRef = 19,
            useTertiary = true
        )
        CourseModule.DNA_VIRUSES -> LabBannerSpec(
            headline = "Nuclear vs Cytoplasmic DNA Replication",
            summary = "Most DNA viruses replicate in the host nucleus (Poxviruses replicate in the cytoplasm) and produce diagnostic markers such as CMV 'Owl's eye' nuclear inclusions.",
            slideRef = 7,
            useTertiary = false,
            usePrimary = true
        )
        CourseModule.RNA_VIRUSES -> LabBannerSpec(
            headline = "RNA Polarity (+ssRNA / -ssRNA), Mutation & PCR",
            summary = "RNA viruses replicate mostly in the cytoplasm (Influenza in the nucleus), mutate rapidly without proofreading, and are diagnosed by ELISA, Western blot, RDTs, cell culture, and PCR.",
            slideRef = 5,
            useTertiary = true
        )
        CourseModule.NORMAL_FLORA -> LabBannerSpec(
            headline = "Colonized Sites vs Normally Sterile Compartments",
            summary = "Commensal flora inhabits skin, mucosa, and lower GIT while CSF, blood, and alveoli remain sterile; displaced flora (e.g., gut E. coli in UTI) causes opportunistic infection.",
            slideRef = 18,
            useTertiary = false
        )
        CourseModule.BACTERIA_STRUCTURE -> LabBannerSpec(
            headline = "Prokaryote Anatomy, Catalase/Coagulase & Flagella",
            summary = "Prokaryotes lack a true nucleus and use 70S ribosomes and peptidoglycan walls; bacteria are classified by shape, Gram stain, spores, O2 need, catalase/coagulase tests, flagella, and pathogenicity.",
            slideRef = 27,
            useTertiary = false,
            usePrimary = true
        )
        CourseModule.INTRO_PARASITOLOGY -> LabBannerSpec(
            headline = "Symbiosis, Hosts, Vectors & Major Parasite Taxa",
            summary = "Endoparasites cause infection while ectoparasites cause infestation; definitive hosts carry sexual adults and biological vectors support parasite development across Helminthes, Protozoa, and Entomology.",
            slideRef = 20,
            useTertiary = true
        )
        CourseModule.BLOOD_TREMATODES -> LabBannerSpec(
            headline = "Egg Spines, Flame Cells & Freshwater Snail Vectors",
            summary = "Dioecious blood flukes held in the male gynaecophoral canal are diagnosed by terminal (S. haematobium), lateral (S. mansoni), or rudimentary (S. japonicum) egg spines and treated with Praziquantel.",
            slideRef = 11,
            useTertiary = false
        )
        CourseModule.INTRO_DISEASE -> LabBannerSpec(
            headline = "Concepts & Koch's Postulates",
            summary = "Foundations of host-pathogen relationships and causality.",
            slideRef = 8,
            useTertiary = false,
            usePrimary = true
        )
    }

    val containerColor = when {
        spec.usePrimary -> MaterialTheme.colorScheme.primaryContainer
        spec.useTertiary -> MaterialTheme.colorScheme.tertiaryContainer
        else -> MaterialTheme.colorScheme.secondaryContainer
    }
    val contentColor = when {
        spec.usePrimary -> MaterialTheme.colorScheme.onPrimaryContainer
        spec.useTertiary -> MaterialTheme.colorScheme.onTertiaryContainer
        else -> MaterialTheme.colorScheme.onSecondaryContainer
    }
    val accentColor = when {
        spec.usePrimary -> MaterialTheme.colorScheme.primary
        spec.useTertiary -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.secondary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Biotech,
                        contentDescription = null,
                        tint = accentColor
                    )
                    Text(
                        text = "PART ${module.order} • LAB GUIDE",
                        style = MaterialTheme.typography.labelMedium,
                        color = contentColor
                    )
                }

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onOpenSlide(spec.slideRef) },
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Slide ${spec.slideRef}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Slide ${spec.slideRef}",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Text(
                text = spec.headline,
                style = MaterialTheme.typography.titleLarge,
                color = contentColor
            )

            Text(
                text = spec.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor
            )
        }
    }
}

@Composable
private fun ClassificationGroupCard(
    group: LabClassificationGroup,
    onOpenSlide: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = group.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenSlide),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = group.badge.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = group.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            group.items.forEach { item ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BacterialProfileCard(
    profile: BacterialProfile,
    onOpenSlide: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("organism_card_${profile.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = profile.groupLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenSlide),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Slide ${profile.slideRef}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Slide ${profile.slideRef}",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Text(
                text = profile.species,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = profile.stainAndMorphology,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                profile.keyCharacteristics.forEach { trait ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = trait,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            val diseasesText = remember(profile.id) { "Diseases: ${profile.diseases.joinToString(", ")}" }
            val specimensText = remember(profile.id) { "Specimens: ${profile.specimens.joinToString(", ")}" }
            val diagnosticsText = remember(profile.id) { "Diagnostics: ${profile.diagnosticTechniques.joinToString(", ")}" }
            val drugsText = remember(profile.id) { "Drugs / Management: ${profile.drugsOfChoice.joinToString(", ")}" }

            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = diseasesText,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = specimensText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = diagnosticsText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Medication,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = drugsText,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun RobertKochCard(onOpenSlide7: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Science,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "1843–1910 • FOUNDER",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenSlide7)
                        .testTag("koch_slide_7_chip"),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Slide 7",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Slide 7",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Text(
                text = "Heinrich Hermann Robert Koch",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Text(
                text = "German physician and pioneering microbiologist, considered one of the founding figures of modern bacteriology.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            MicrobiologyRepository.kochTechniques.forEach { tech ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = tech,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
private fun PostulateStepCard(
    postulate: KochPostulate,
    isChecked: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isChecked) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.outlineVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.5.dp, borderColor, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("postulate_card_${postulate.number}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(
                                if (isChecked) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceVariant
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${postulate.number}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isChecked) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Text(
                        text = postulate.keyword,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Icon(
                    imageVector = if (isChecked) Icons.Default.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = if (isChecked) "Marked understood" else "Mark as understood",
                    tint = if (isChecked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                )
            }

            Text(
                text = postulate.statement,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Lab step: ${postulate.labAction}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun SignificanceCard(onOpenSlide9: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Significance & Germ Theory",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenSlide9),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "SLIDE 9",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            MicrobiologyRepository.kochImportance.forEach { item ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.secondary)
                    )
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LimitationCard(limitation: KochLimitation) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.WarningAmber,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = limitation.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = limitation.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                limitation.examples.forEach { example ->
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = example,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }
    }
}
