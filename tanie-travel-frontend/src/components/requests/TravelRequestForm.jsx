import {useState} from 'react'

const initialForm = {
    departureCityId: '',
    destinationId: '',
    departureDateFrom: '',
    departureDateTo: '',
    nightsFrom: '7',
    nightsTo: '10',
    adults: '2',
    children: '0',
    maxPrice: '',
    comment: ''
}

function TravelRequestForm({departureCities, destinations, disabled, onCreate}) {
    const [form, setForm] = useState(initialForm)
    const [errors, setErrors] = useState({})
    const [submitting, setSubmitting] = useState(false)
    const [submitError, setSubmitError] = useState('')
    const [success, setSuccess] = useState(false)

    function handleChange(event) {
        const {name, value} = event.target

        setForm(previous => ({
            ...previous,
            [name]: value
        }))

        setErrors(previous => ({
            ...previous,
            [name]: undefined
        }))

        setSuccess(false)
        setSubmitError('')
    }

    function validateForm() {
        const errors = {}

        if (!form.departureCityId) {
            errors.departureCityId = 'Wybierz miejsce wylotu'
        }

        if (!form.destinationId) {
            errors.destinationId = 'Wybierz kierunek'
        }

        const today = new Date()
        const todayDate = [
            today.getFullYear(),
            String(today.getMonth() + 1).padStart(2, '0'),
            String(today.getDate()).padStart(2, '0')
        ].join('-')

        if (!form.departureDateFrom || form.departureDateFrom < todayDate) {
            errors.departureDateFrom = 'Podaj prawidłową datę wylotu'
        }

        if (!form.departureDateTo || form.departureDateTo < form.departureDateFrom) {
            errors.departureDateTo = 'Podaj prawidłową datę końcową'
        }

        if (!form.nightsFrom || !Number.isInteger(Number(form.nightsFrom))
            || Number(form.nightsFrom) <= 0) {
            errors.nightsFrom = 'Podaj prawidłową liczbę nocy'
        }

        if (!form.nightsTo || !Number.isInteger(Number(form.nightsTo))
            || Number(form.nightsTo) <= 0
            || Number(form.nightsTo) < Number(form.nightsFrom)) {
            errors.nightsTo = 'Podaj prawidłowy zakres liczby nocy'
        }

        if (!form.adults || !Number.isInteger(Number(form.adults))
            || Number(form.adults) <= 0) {
            errors.adults = 'Podaj liczbę osób dorosłych'
        }

        if (!form.children || !Number.isInteger(Number(form.children))
            || Number(form.children) < 0) {
            errors.children = 'Podaj prawidłową liczbę dzieci'
        }

        if (!/^\d{1,8}(\.\d{1,2})?$/.test(form.maxPrice) || Number(form.maxPrice) <= 0) {
            errors.maxPrice = 'Podaj prawidłowy budżet'
        }

        return errors
    }

    async function handleSubmit(event) {
        event.preventDefault()

        if (submitting || disabled) {
            return
        }

        setSubmitError('')
        setSuccess(false)

        const validationErrors = validateForm()
        setErrors(validationErrors)

        if (Object.keys(validationErrors).length > 0) {
            return
        }

        setSubmitting(true)

        try {
            await onCreate({
                ...form,
                departureCityId: Number(form.departureCityId),
                destinationId: Number(form.destinationId),
                nightsFrom: Number(form.nightsFrom),
                nightsTo: Number(form.nightsTo),
                adults: Number(form.adults),
                children: Number(form.children),
                maxPrice: Number(form.maxPrice)
            })

            setForm(initialForm)
            setSuccess(true)
        } catch (error) {
            setSubmitError(error.message)
        } finally {
            setSubmitting(false)
        }
    }

    const fields = [
        {name: 'departureDateFrom', label: 'Wylot od', type: 'date'},
        {name: 'departureDateTo', label: 'Wylot do', type: 'date'},
        {name: 'nightsFrom', label: 'Liczba nocy od', type: 'number', min: 1},
        {name: 'nightsTo', label: 'Liczba nocy do', type: 'number', min: 1},
        {name: 'adults', label: 'Dorośli', type: 'number', min: 1},
        {name: 'children', label: 'Dzieci', type: 'number', min: 0},
        {name: 'maxPrice', label: 'Maksymalny budżet (PLN)', type: 'number', min: 0.01, step: 0.01}
    ]

    return (
        <form className="travel-request-form" onSubmit={handleSubmit} noValidate>
            <h2>Nowe zapytanie</h2>

            <div className="request-form-grid">
                <label className="request-field">
                    Miejsce wylotu
                    <select
                        name="departureCityId"
                        value={form.departureCityId}
                        onChange={handleChange}
                        aria-invalid={Boolean(errors.departureCityId)}
                        disabled={submitting || disabled}
                    >
                        <option value="">Wybierz miasto</option>
                        {departureCities.map(city => (
                            <option key={city.id} value={city.id}>{city.name}</option>
                        ))}
                    </select>
                    {errors.departureCityId && (
                        <small className="request-error">{errors.departureCityId}</small>
                    )}
                </label>

                <label className="request-field">

                    Kierunek

                    <select
                        name="destinationId"
                        value={form.destinationId}
                        onChange={handleChange}
                        aria-invalid={Boolean(errors.destinationId)}
                        disabled={submitting || disabled}
                    >
                        <option value="">Wybierz kierunek</option>
                        {destinations.map(destination => (
                            <option key={destination.id} value={destination.id}>
                                {destination.name}
                            </option>
                        ))}
                    </select>
                    {errors.destinationId && (
                        <small className="request-error">{errors.destinationId}</small>
                    )}
                </label>

                {fields.map(field => (
                    <label className="request-field" key={field.name}>
                        {field.label}
                        <input
                            type={field.type}
                            name={field.name}
                            min={field.min}
                            step={field.step}
                            value={form[field.name]}
                            onChange={handleChange}
                            aria-invalid={Boolean(errors[field.name])}
                            disabled={submitting}
                        />
                        {errors[field.name] && (
                            <small className="request-error">{errors[field.name]}</small>
                        )}
                    </label>
                ))}

                <label className="request-field request-field--full">
                    Dodatkowe wymagania
                    <textarea
                        name="comment"
                        value={form.comment}
                        onChange={handleChange}
                        placeholder="Np. hotel blisko plaży, All Inclusive..."
                        rows={4}
                        disabled={submitting}
                    />
                </label>
            </div>

            {submitError && <p className="request-error" role="alert">{submitError}</p>}
            {success && (
                <p className="request-success" role="status">
                    Zapytanie zostało wysłane.
                </p>
            )}

            <button type="submit" className="request-submit" disabled={disabled || submitting}>
                {submitting ? 'Wysyłanie...' : 'Wyślij zapytanie'}
            </button>
        </form>
    )
}

export default TravelRequestForm