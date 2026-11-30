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