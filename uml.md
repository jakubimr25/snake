# UML – Snake

## Triedy

```
┌──────────────────────────────────┐
│               Hra                │
├──────────────────────────────────┤
│ - body: int                      │
│ - koniec: boolean                │
│ - hraciePolicko: HraciePolicko   │
│ - dangerZone: DangerZone         │
│ - had: Had                       │
│ - hrac: Hrac                     │
│ - manazer: Manazer               │
│ - text: BlokTextu                │
├──────────────────────────────────┤
│ + Hra()                          │
│ + start(): void                  │
│ + tik(): void                    │
│ + posunHore(): void              │
│ + posunDole(): void              │
│ + posunVlavo(): void             │
│ + posunVpravo(): void            │
│ + koniecHry(): void              │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│          HraciePolicko           │
├──────────────────────────────────┤
│ - velkost: int                   │
│ - jablko: Jablko                 │
├──────────────────────────────────┤
│ + HraciePolicko()                │
│ + jeJablkoNa(x: int, y: int):    │
│       boolean                    │
│ + premiestniJablko(): void       │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│             Jablko               │
├──────────────────────────────────┤
│ - x: int                         │
│ - y: int                         │
│ - stvorec: Stvorec               │
├──────────────────────────────────┤
│ + Jablko()                       │
│ + premiestni(): void             │
│ + dajX(): int                    │
│ + dajY(): int                    │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│           DangerZone             │
├──────────────────────────────────┤
│ - x: int                         │
│ - y: int                         │
│ - velkost: int                   │
│ - stvorec: Stvorec               │
├──────────────────────────────────┤
│ + DangerZone(x: int, y: int,     │
│       velkost: int)              │
│ + jeTu(x: int, y: int): boolean  │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│               Had                │
├──────────────────────────────────┤
│ - pozicia: int[][]               │
│ - clanky: Stvorec[]              │
│ - dlzka: int                     │
├──────────────────────────────────┤
│ + Had()                          │
│ + pohyb(x: int, y: int): void    │
│ + kontrolaKolizie(): boolean     │
│ + zvacsi(): void                 │
│ + dajX(): int                    │
│ + dajY(): int                    │
│ - novyClanok(): Stvorec          │
│ - nakresli(): void               │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│              Hrac                │
├──────────────────────────────────┤
│ - had: Had                       │
│ - smerX: int                     │
│ - smerY: int                     │
├──────────────────────────────────┤
│ + Hrac(had: Had)                 │
│ + inputHore(): void              │
│ + inputDole(): void              │
│ + inputVlavo(): void             │
│ + inputVpravo(): void            │
│ + pohniHadom(): void             │
└──────────────────────────────────┘
```

## Vzťahy

| Od | Typ | Ku |
|---|---|---|
| Hra | kompozícia ◆ | HraciePolicko |
| Hra | kompozícia ◆ | DangerZone |
| Hra | kompozícia ◆ | Had |
| Hra | kompozícia ◆ | Hrac |
| HraciePolicko | kompozícia ◆ | Jablko |
| Hrac | asociácia → | Had |

Kosoštvorec ◆ je na strane triedy, ktorá objekt vlastní.
Triedy `Manazer`, `BlokTextu` a `Stvorec` sú z knižnice ShapesGE.
