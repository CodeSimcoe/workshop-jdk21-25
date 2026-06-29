package fr.sciam.workshop.javase.structuredconcurrency;

import fr.sciam.workshop.javase.structuredconcurrency.Villes.Ville;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.FailedException;
import java.util.concurrent.StructuredTaskScope.Joiner;
import java.util.concurrent.StructuredTaskScope.Subtask;
import java.util.concurrent.StructuredTaskScope.Subtask.State;
import java.util.concurrent.StructuredTaskScope.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class MainStructuredConcurrency {

  List<Ville> VILLES = List.of(Villes.NICE, Villes.PARIS, Villes.PONT_A_MOUSSON, Villes.TOULON);

  private final ServiceMeteo serviceMeteoPrincipal = new ServiceMeteoPrincipal();
  private final ServiceMeteo serviceMeteoRestreint = new ServiceMeteoRestreint();

  public static void main(String[] args) throws InterruptedException {

    MainStructuredConcurrency structuredConcurrency = new MainStructuredConcurrency();

    System.out.println("Création du bulletin météo");
    structuredConcurrency.creerBulletinMeteo();
    System.out.println();

    System.out.println("Obtenir plus haute température");
    structuredConcurrency.obtenirPlusHauteTemperature();
    System.out.println();

    System.out.println("Obtenir température anySuccessfulResultOrThrow");
    structuredConcurrency.obtenirTemperatureAnySuccessful();
    System.out.println();

    System.out.println("Obtenir température obtenirTemperatureAllUntil");
    structuredConcurrency.obtenirTemperatureAllUntil();
    System.out.println();
  }

  private void creerBulletinMeteo() throws InterruptedException {

  }

  private void obtenirPlusHauteTemperature() throws InterruptedException {

  }

  private void obtenirTemperatureAnySuccessful() throws InterruptedException {

  }

  private void obtenirTemperatureAllUntil() throws InterruptedException {

  }
}