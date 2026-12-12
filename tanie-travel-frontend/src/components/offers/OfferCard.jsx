import { Star } from 'lucide-react'
import { Link } from 'react-router'

import TravelerIcons from './TravelerIcons.jsx'

import {
    formatDate,
    formatPrice,
} from '../../utils/formatters.js'
import HotOfferBadge from "./HotOfferBadge.jsx";

function OfferCard({ offer }) {
    return (
        <article className="offer-card">
            <div className="offer-card__image">
                {offer.hotelThumbnailUrl ? (
                    <img
                        src={offer.hotelThumbnailUrl}
                        alt={offer.hotelName}
                        loading="lazy"
                    />
                ) : (
                    <div className="offer-card__placeholder">
                        Brak zdjęcia
                    </div>
                )}

                {offer.hotelStars > 0 && (
                    <div
                        className="offer-card__stars"
                        aria-label={`${offer.hotelStars} gwiazdek`}
                    >
                        {Array.from({
                            length: offer.hotelStars,
                        }).map((_, index) => (
                            <Star
                                key={index}
                                size={18}
                                strokeWidth={1.8}
                                fill="currentColor"
                            />
                        ))}
                    </div>
                )}
            </div>

            <div className="offer-card__body">
                <div className="offer-card__heading">
                    <p className="offer-card__destination">
                        {offer.destinationName}
                        {offer.countryName
                            ? ` · ${offer.countryName}`
                            : ''}
                    </p>

                    <h3>
                        {offer.hotelName}
                    </h3>

                    {offer.hotelRating && (
                        <div className="offer-card__rating">
                            {offer.hotelRating} / 5
                        </div>
                    )}
                </div>

                <div className="offer-card__details">
                    <div className="offer-detail">
                        <span className="offer-detail__label">
                          Termin
                        </span>

                        <strong>
                            {formatDate(
                                offer.departureDate,
                            )}
                            {' – '}
                            {formatDate(
                                offer.returnDate,
                            )}
                        </strong>
                    </div>

                    <div className="offer-detail">
                        <span className="offer-detail__label">
                          Długość
                        </span>

                        <strong>
                            {offer.nights} nocy
                        </strong>
                    </div>

                    <div className="offer-detail">
                        <span className="offer-detail__label">
                          Wylot
                        </span>
                        <strong>
                            {offer.departureCityName}
                        </strong>
                    </div>

                    <div className="offer-detail">
                        <span className="offer-detail__label">
                          Wyżywienie
                        </span>

                        <strong>
                            {offer.mealTypeName}
                        </strong>
                    </div>

                    <div className="offer-detail">
                        <span className="offer-detail__label">
                          Podróżni
                        </span>

                        <TravelerIcons adults={offer.adults} children={offer.children}/>
                    </div>
                </div>

                <HotOfferBadge priceAnalysis={offer.priceAnalysis} currency={offer.currency}/>

                <div className="offer-card__footer">
                    <div className="offer-card__price-wrapper">
                        <span className="offer-card__price-label">
                          Cena łącznie
                        </span>

                        <strong className="offer-card__price">
                            {formatPrice(
                                offer.price,
                                offer.currency,
                            )}
                        </strong>
                    </div>

                    <Link to={`/offers/${offer.id}`} className="offer-card__button">
                        Zobacz ofertę
                    </Link>
                </div>
            </div>
        </article>
    )
}

export default OfferCard