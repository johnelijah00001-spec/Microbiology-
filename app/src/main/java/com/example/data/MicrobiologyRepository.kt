package com.example.data

object MicrobiologyRepository {

    const val COURSE_TITLE = "Medical Microbiology Series"
    const val AUTHORS = "Mr. Vianey and Dr. Anisia"

    val modules: List<CourseModule> = CourseModule.entries.sortedBy { it.order }

    fun slidesFor(module: CourseModule): List<DocumentSlideSummary> = when (module) {
        CourseModule.INTRO_DISEASE -> IntroModuleData.slides
        CourseModule.GRAM_NEGATIVE -> GramNegativeModuleData.slides
        CourseModule.GRAM_POSITIVE -> GramPositiveModuleData.slides
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> MycobacteriaSpirochaetesModuleData.slides
        CourseModule.INTRO_VIROLOGY -> IntroVirologyModuleData.slides
        CourseModule.INTRO_MYCOLOGY -> IntroMycologyModuleData.slides
        CourseModule.DNA_VIRUSES -> DnaVirusesModuleData.slides
        CourseModule.RNA_VIRUSES -> RnaVirusesModuleData.slides
        CourseModule.NORMAL_FLORA -> NormalFloraModuleData.slides
        CourseModule.BACTERIA_STRUCTURE -> BacteriaStructureModuleData.slides
        CourseModule.INTRO_PARASITOLOGY -> IntroParasitologyModuleData.slides
        CourseModule.BLOOD_TREMATODES -> BloodTrematodesModuleData.slides
    }

    fun objectivesFor(module: CourseModule): List<String> = when (module) {
        CourseModule.INTRO_DISEASE -> IntroModuleData.learningObjectives
        CourseModule.GRAM_NEGATIVE -> GramNegativeModuleData.learningObjectives
        CourseModule.GRAM_POSITIVE -> GramPositiveModuleData.learningObjectives
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> MycobacteriaSpirochaetesModuleData.learningObjectives
        CourseModule.INTRO_VIROLOGY -> IntroVirologyModuleData.learningObjectives
        CourseModule.INTRO_MYCOLOGY -> IntroMycologyModuleData.learningObjectives
        CourseModule.DNA_VIRUSES -> DnaVirusesModuleData.learningObjectives
        CourseModule.RNA_VIRUSES -> RnaVirusesModuleData.learningObjectives
        CourseModule.NORMAL_FLORA -> NormalFloraModuleData.learningObjectives
        CourseModule.BACTERIA_STRUCTURE -> BacteriaStructureModuleData.learningObjectives
        CourseModule.INTRO_PARASITOLOGY -> IntroParasitologyModuleData.learningObjectives
        CourseModule.BLOOD_TREMATODES -> BloodTrematodesModuleData.learningObjectives
    }

    fun keyTermsFor(module: CourseModule): List<KeyTerm> = when (module) {
        CourseModule.INTRO_DISEASE -> IntroModuleData.keyTerms
        CourseModule.GRAM_NEGATIVE -> GramNegativeModuleData.keyTerms
        CourseModule.GRAM_POSITIVE -> GramPositiveModuleData.keyTerms
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> MycobacteriaSpirochaetesModuleData.keyTerms
        CourseModule.INTRO_VIROLOGY -> IntroVirologyModuleData.keyTerms
        CourseModule.INTRO_MYCOLOGY -> IntroMycologyModuleData.keyTerms
        CourseModule.DNA_VIRUSES -> DnaVirusesModuleData.keyTerms
        CourseModule.RNA_VIRUSES -> RnaVirusesModuleData.keyTerms
        CourseModule.NORMAL_FLORA -> NormalFloraModuleData.keyTerms
        CourseModule.BACTERIA_STRUCTURE -> BacteriaStructureModuleData.keyTerms
        CourseModule.INTRO_PARASITOLOGY -> IntroParasitologyModuleData.keyTerms
        CourseModule.BLOOD_TREMATODES -> BloodTrematodesModuleData.keyTerms
    }

    val allKeyTerms: List<KeyTerm> =
        IntroModuleData.keyTerms +
            GramNegativeModuleData.keyTerms +
            GramPositiveModuleData.keyTerms +
            MycobacteriaSpirochaetesModuleData.keyTerms +
            IntroVirologyModuleData.keyTerms +
            IntroMycologyModuleData.keyTerms +
            DnaVirusesModuleData.keyTerms +
            RnaVirusesModuleData.keyTerms +
            NormalFloraModuleData.keyTerms +
            BacteriaStructureModuleData.keyTerms +
            IntroParasitologyModuleData.keyTerms +
            BloodTrematodesModuleData.keyTerms

    fun classificationsFor(module: CourseModule): List<LabClassificationGroup> = when (module) {
        CourseModule.INTRO_DISEASE -> emptyList()
        CourseModule.GRAM_NEGATIVE -> GramNegativeModuleData.classificationGroups
        CourseModule.GRAM_POSITIVE -> GramPositiveModuleData.classificationGroups
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> MycobacteriaSpirochaetesModuleData.classificationGroups
        CourseModule.INTRO_VIROLOGY -> IntroVirologyModuleData.classificationGroups
        CourseModule.INTRO_MYCOLOGY -> IntroMycologyModuleData.classificationGroups
        CourseModule.DNA_VIRUSES -> DnaVirusesModuleData.classificationGroups
        CourseModule.RNA_VIRUSES -> RnaVirusesModuleData.classificationGroups
        CourseModule.NORMAL_FLORA -> NormalFloraModuleData.classificationGroups
        CourseModule.BACTERIA_STRUCTURE -> BacteriaStructureModuleData.classificationGroups
        CourseModule.INTRO_PARASITOLOGY -> IntroParasitologyModuleData.classificationGroups
        CourseModule.BLOOD_TREMATODES -> BloodTrematodesModuleData.classificationGroups
    }

    fun bacteriaFor(module: CourseModule): List<BacterialProfile> = when (module) {
        CourseModule.INTRO_DISEASE -> emptyList()
        CourseModule.GRAM_NEGATIVE -> GramNegativeModuleData.bacterialProfiles
        CourseModule.GRAM_POSITIVE -> GramPositiveModuleData.bacterialProfiles
        CourseModule.MYCOBACTERIA_SPIROCHAETES -> MycobacteriaSpirochaetesModuleData.bacterialProfiles
        CourseModule.INTRO_VIROLOGY -> IntroVirologyModuleData.bacterialProfiles
        CourseModule.INTRO_MYCOLOGY -> IntroMycologyModuleData.bacterialProfiles
        CourseModule.DNA_VIRUSES -> DnaVirusesModuleData.bacterialProfiles
        CourseModule.RNA_VIRUSES -> RnaVirusesModuleData.bacterialProfiles
        CourseModule.NORMAL_FLORA -> NormalFloraModuleData.bacterialProfiles
        CourseModule.BACTERIA_STRUCTURE -> BacteriaStructureModuleData.bacterialProfiles
        CourseModule.INTRO_PARASITOLOGY -> IntroParasitologyModuleData.bacterialProfiles
        CourseModule.BLOOD_TREMATODES -> BloodTrematodesModuleData.bacterialProfiles
    }

    val allBacteria: List<BacterialProfile> =
        GramNegativeModuleData.bacterialProfiles +
            GramPositiveModuleData.bacterialProfiles +
            MycobacteriaSpirochaetesModuleData.bacterialProfiles +
            IntroVirologyModuleData.bacterialProfiles +
            IntroMycologyModuleData.bacterialProfiles +
            DnaVirusesModuleData.bacterialProfiles +
            RnaVirusesModuleData.bacterialProfiles +
            NormalFloraModuleData.bacterialProfiles +
            BacteriaStructureModuleData.bacterialProfiles +
            IntroParasitologyModuleData.bacterialProfiles +
            BloodTrematodesModuleData.bacterialProfiles

    val kochTechniques: List<String> = IntroModuleData.kochTechniques
    val kochPostulates: List<KochPostulate> = IntroModuleData.kochPostulates
    val kochImportance: List<String> = IntroModuleData.kochImportance
    val kochLimitations: List<KochLimitation> = IntroModuleData.kochLimitations

    val allQuestions: List<DocumentQuestion> =
        IntroModuleData.questions +
            GramNegativeModuleData.questions +
            GramPositiveModuleData.questions +
            MycobacteriaSpirochaetesModuleData.questions +
            IntroVirologyModuleData.questions +
            IntroMycologyModuleData.questions +
            DnaVirusesModuleData.questions +
            RnaVirusesModuleData.questions +
            NormalFloraModuleData.questions +
            BacteriaStructureModuleData.questions +
            IntroParasitologyModuleData.questions +
            BloodTrematodesModuleData.questions

    val allQuizItems: List<QuizItem> =
        IntroModuleData.quizItems +
            GramNegativeModuleData.quizItems +
            GramPositiveModuleData.quizItems +
            MycobacteriaSpirochaetesModuleData.quizItems +
            IntroVirologyModuleData.quizItems +
            IntroMycologyModuleData.quizItems +
            DnaVirusesModuleData.quizItems +
            RnaVirusesModuleData.quizItems +
            NormalFloraModuleData.quizItems +
            BacteriaStructureModuleData.quizItems +
            IntroParasitologyModuleData.quizItems +
            BloodTrematodesModuleData.quizItems

    fun quizItemsFor(filterModule: CourseModule?): List<QuizItem> =
        if (filterModule == null) allQuizItems else allQuizItems.filter { it.module == filterModule }

    fun questionsFor(filterModule: CourseModule?): List<DocumentQuestion> =
        if (filterModule == null) allQuestions else allQuestions.filter { it.module == filterModule }

    fun nextModule(module: CourseModule): CourseModule? =
        modules.firstOrNull { it.order == module.order + 1 }

    fun previousModule(module: CourseModule): CourseModule? =
        modules.firstOrNull { it.order == module.order - 1 }
}
