import { Flame, TreePalm } from 'lucide-react'

import OfferCard from './OfferCard.jsx'

import '../../styles/offers.css'

function OffersSection({offers, totalElements, loading, error, isHotOffers}) {
    return (
        <section className="offers-section" id="offers">
            { isHotOffers ? (
                <div className="hot-offers-header">
                    <div className="hot-offers-header__main">
                        <div className="hot-offers-header__fire">
                            <Flame size={31} strokeWidth={2.1} />
                        </div>

                        <div>
                            <span className="hot-offers-header__eyebrow">
                                CZAS NA OKAZJE
                            </span>

                            <h2>Gorące oferty</h2>

                            <p>
                                Wakacje w cenach bliskich historycznemu minimum
                            </p>
                        </div>
                    </div>

                    <div className="hot-badge">
                        <span className="hot-badge__dot" />
                        HOT
                    </div>
                </div>
            ) : (
                <div className="offers-section-header">
                    <div>
                        <h2>Wyniki wyszukiwania</h2>

                        {!loading && !error && (
                            <p>Liczba znalezionych ofert: {totalElements}</p>
                        )}
                    </div>
                </div>
            )}

            {loading && (<p>Ładowanie ofert...</p>)}

            {error && (<p className="error-message"> {error} </p>)}

            {!loading && !error && offers.length === 0 && (
                <div className="offers-empty">
                    <TreePalm
                        className="offers-empty__icon"
                        size={42}
                        strokeWidth={1.7}
                    />

                    <h3>
                        {isHotOffers
                            ? 'Brak gorących ofert'
                            : 'Brak pasujących ofert'}
                    </h3>

                    <p>
                        {isHotOffers
                            ? 'Obecnie nie znaleźliśmy ofert bliskich historycznemu minimum'
                            : 'Spróbuj zmienić kierunek, daty lub liczbę podróżnych'}
                    </p>
                </div>
            )}

            {!loading && !error && offers.length > 0 && (
                <div className="offers-grid">
                    {offers.map((offer) => (
                        <OfferCard key={offer.id} offer={offer}/>
                    ))}
                </div>
            )}
        </section>
    )
}

export default OffersSection