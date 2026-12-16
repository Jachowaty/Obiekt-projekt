# Obiekt-projekt
Projekt SZF - System zarządzania flotą pojazdów pozwala użytkowniką na zarządzanie pojazdami, bazuje na zapisywaniu danych w pliku txt, wiele klas pracuje na tych danych tworząc raporty lub pomagając w szukaniu danych. Dokumentacja projektu - głowne założenia oraz plany i opis co ma co robić znajdują się w pliku "system_zarządzania_flotą_pojazdów.pdf". W README będzie na bierząco aktualizowanie nowych klas oraz opis ich działania. 

## Szukanie oraz filtrowanie danych
Klasa vehicleSearch pozwala na wyszukiwanie/filtrowanie danych oraz ich wyświetlanie, można wyszukać albo 1 typ danych np. rok
albo wyświetlić wszystkie pojazdy po kliknięciu enter. Gdy wyszukejmy dane funkcja jest case-insensitive dla ułatwienia procesu. 
Wyszukiwanie danych rownież jest case-insensitive więc np. podczas szukania modelu r8 oraz R8 da taki sam wynik.
Po podaniu złego typu danych (registration, brand, model, year, mileage, availability) system zwraca błąd i wyłącza swój proces.
