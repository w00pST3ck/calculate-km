; Offer: An iFood ride offer
; (make-offer value km minutes stops)
;   value:   how much the driver earns
;   km:      total distance (pickup + delivery) in kilometers
;   minutes: estimated time, given by iFood, in minutes
;   stops:   number of stops on the ride (minimum 2, pickup and delivery)

; MotoCosts: motorcycle cost per km ridden
; (make-moto-costs fuel-price km-per-liter upkeep-per-km)
;   fuel-price:     cost per liter, in R$
;   km-per-liter:   how many km the bike does per liter
;   upkeep-per-km:  oil, tires, chain kit

; Targets: goals
; (make-targets min-per-km min-per-hour time-factor)
;   min-per-km:     minimum earning per km (e.g. R$1.50 per km)
;   min-per-hour:   minimum earning per hour
;   time-factor:    iFood time correction (e.g. 1,3)

; Verdict: is it worth it or not
; - "worth it"      (above both targets)
; - "borderline"    (hits one target, misses the other)
; - "not worth it"  (below both targets)

Upkeep:
oil:            change every 1,500km, cost R$50.00
oil filter:     change every 3,000km, cost R$25.00
tires:          change every 15,000km, cost R$500.00
chain kit:      change every 20,000km, cost R$200.00

My numbers:
Gasoline: R$6.39 per liter | the bike gets 40 km per liter | 6.39 / 40 = R$0.160/km
Ethanol:  R$4.89 per liter | the bike gets 32 km per liter | 4.89 / 32 = R$0.153/km

Upkeep per km:
oil:        0.0333
filter:     0.0083
tires:      0.0333
chain kit:  0.0100
total:      R$0.085/km

Total cost per km (gasoline + upkeep): 0.160 + 0.085 ≈ R$0.245/km
Total cost per km (ethanol + upkeep): 0.153 + 0.085 ≈ R$0.238/km

Schedule:
Lunch:   Monday to Friday, 11:00 - 15:00   (5 x 4 h = 20 h)
Night:   Thursday and Friday, 19:00 - 23:00 (2 x 4 h = 8 h)
total:   28 h per week
testing: Saturdays and late nights (Friday to Saturday)

Targets (net, after bike costs):
per week:  R$500.00 minimum (about R$2,000.00 per month)
per hour:  R$30.00 ideal | R$17.86 minimum (500 / 28 h)
per km:    R$1.50 minimum

Decision: all targets use NET values (offer value minus bike costs).
net per km = offer per km - total cost per km
example: R$12.00 offer, 8 km -> 12.00 / 8 = R$1.50/km gross
1.50 - 0.245 = R$1.255/km net -> below target

; MotoCosts -> Number
; calculates the bike's total cost per km (fuel + upkeep), in R$
; given: fuel R$6.39, 40 km per liter, upkeep R$0.085/km
; expect: 0.24475
(define (cost-per-km costs) 0)

; Offer -> Number
; calculates how much the offer pays per km (gross)
; given: offer R$12.00, 8 km
; expect: 1.50
(define (gross-per-km offer) 0)

; Offer MotoCosts -> Number
; calculates what is left of the offer after bike costs
; given: offer R$12.00, 8 km; cost R$0.24475/km
; expect: 12.00 - 8 * 0.24475 = 10.042
(define (net-value offer costs) 0)

; Offer MotoCosts -> Number
; calculates the net earnings per km
; given: offer R$12.00, 8 km; cost R$0.24475/km
; expect: 10.042 / 8 = 1.25525
(define (net-per-km offer costs) 0)

; Offer Targets -> Number
; calculates the real time of the ride, correcting iFood's estimate
; given: offer 25 min; time-factor 1.3
; expect: 32.5
(define (real-minutes offer targets) 0)

; Offer MotoCosts Targets -> Number
; calculates the net earnings per hour
; given: offer R$12.00, 8 km, 25 min; cost R$0.24475/km; time-factor 1.3
; expect: 10.042 / (32.5 / 60) = 18.54
(define (net-per-hour offer costs targets) 0)

; Offer MotoCosts Targets -> Verdict
; decides if the offer is worth it, comparing net values to the targets
; targets: R$1.50/km net, R$30.00/h net, time-factor 1.3
; given: R$20.00, 8 km, 20 min -> R$2.26/km, R$41.64/h
; expect: "worth it"
; given: R$15.00, 6 km, 40 min -> R$2.26/km, R$15.61/h
; expect: "borderline"
; given: R$12.00, 8 km, 25 min -> R$1.26/km, R$18.54/h
; expect: "not worth it"
(define (verdict offer costs targets) 0)