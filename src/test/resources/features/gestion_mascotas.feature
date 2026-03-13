Feature: Gestión de mascotas en PetStore

  @crud
  Scenario: Ciclo de vida completo de una mascota
    Given que preparo los datos de una nueva mascota con nombre "Firulais"
    When registro la mascota en el sistema
    Then la mascota es creada exitosamente con código 200
    When consulto la información de la mascota registrada
    Then los datos de la mascota son correctos
    When actualizo el nombre de la mascota a "Rex"
    Then la mascota es actualizada exitosamente con código 200
    When elimino la mascota del sistema
    Then la mascota ya no existe en el sistema
