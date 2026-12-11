package cl.ufro.isoft.rickmorty.exception;

public class LocationNotFoundException extends RuntimeException {

  public LocationNotFoundException(String id) {
    super("Ubicación '" + id + "' no encontrada");
  }
}
