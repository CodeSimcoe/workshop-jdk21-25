package fr.sciam.workshop.javase.kdf;

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

import javax.crypto.KDF;
import javax.crypto.SecretKey;
import javax.crypto.spec.HKDFParameterSpec;

public class MainKeyDerivationFunction {

  public static void main(String[] args) throws Exception {

    System.out.println("Generer cles prives");
    Thread.sleep(200);
    genererClesPrives();
    System.out.println();

  }

  private static void genererClesPrives() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {

  }
}

