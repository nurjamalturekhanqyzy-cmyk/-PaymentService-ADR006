package com.example.payment;
import com.tngtech.archunit.junit.*;
import com.tngtech.archunit.lang.ArchRule;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
@AnalyzeClasses(packages="com.example.payment")
class ArchitectureTest {
    @ArchTest static final ArchRule controllerMustNotAccessStorage = noClasses().that().resideInAPackage("..controller..").should().dependOnClassesThat().resideInAPackage("..storage..");
    @ArchTest static final ArchRule serviceMustNotAccessController = noClasses().that().resideInAPackage("..service..").should().dependOnClassesThat().resideInAPackage("..controller..");
}
