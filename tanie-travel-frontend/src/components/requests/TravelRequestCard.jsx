import {Link} from 'react-router'
import {formatDate, formatPrice} from '../../utils/formatters.js'

const STATUS_LABELS = {
    NEW: 'Nowe', IN_PROGRESS: 'W trakcie realizacji', COMPLETED: 'Zakończone', CANCELLED: 'Anulowane'
}

function TravelRequestCard({request, showDetails = true}) {
    return (<article className="travel-request-card">
            <div className="request-card-heading">
                <h3>{request.destinationName}</h3>
                <span className={`request-status request-status--${request.status.toLowerCase()}`}>
                    {STATUS_LABELS[request.status]}
                </span>
            </div>

            <div className="request-card-details">
                <span>Wylot: {request.departureCityName}</span>
                <span>
                    Termin: {formatDate(request.departureDateFrom)} – {formatDate(request.departureDateTo)}
                </span>
                <span>Liczba nocy: {request.nightsFrom}–{request.nightsTo}</span>
                <span>Dorośli: {request.adults} · Dzieci: {request.children}</span>
                <strong>Budżet: {formatPrice(request.maxPrice, 'PLN')}</strong>
            </div>

            {request.comment && (<div className="request-comment">
                    <strong>Dodatkowe wymagania</strong>
                    <p>{request.comment}</p>
                </div>)}

            {request.agentComment && (<div className="request-comment">
                    <strong>Odpowiedź agenta</strong>
                    <p>{request.agentComment}</p>
                </div>)}

            <small className="request-created">
                Utworzono: {formatDate(request.createdAt?.split('T')[0])}
            </small>

            {showDetails && (<Link
                    to={`/my-requests/${request.id}`}
                    className="request-details-link"
                >
                    Zobacz szczegóły
                </Link>)}
        </article>)
}

export default TravelRequestCard