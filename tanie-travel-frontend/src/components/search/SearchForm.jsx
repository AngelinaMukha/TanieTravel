import { useState } from 'react'
import { Search } from 'lucide-react'

const initialForm = {
    departureCityId: '',
    destinationId: '',
    departureFrom: '',
    departureTo: '',
    nights: '',
    adults: '2',
    children: '0'
}

function SearchForm({
                        departureCities,
                        destinations,
                        loading,
                        onSearch
                    }) {
    const [form, setForm] = useState(initialForm)

    function handleChange(event) {
        const { name, value } = event.target

        setForm((currentForm) => ({
            ...currentForm,
            [name]: value
        }))
    }

    function handleSubmit(event) {
        event.preventDefault()
        onSearch(form)
    }

    return (
        <form className="search-form" onSubmit={handleSubmit}>

            <div className="form-field">
                <label htmlFor="departureCityId">
                    Wylot z
                </label>

                <select
                    id="departureCityId"
                    name="departureCityId"
                    value={form.departureCityId}
                    onChange={handleChange}
                    disabled={loading}>

                    <option value="">
                        Dowolne miasto
                    </option>

                    {departureCities.map((city) => (
                        <option key={city.id} value={city.id}>
                            {city.name}
                        </option>
                    ))}
                </select>
            </div>

            <div className="form-field">
                <label htmlFor="destinationId">
                    Kierunek
                </label>

                <select id="destinationId"
                    name="destinationId"
                    value={form.destinationId}
                    onChange={handleChange}
                    disabled={loading}>
                    <option value="">
                        Dowolny kierunek
                    </option>

                    {destinations.map((destination) => (
                        <option key={destination.id} value={destination.id}>
                            {destination.name}
                        </option>
                    ))}
                </select>
            </div>

            <div className="form-field">
                <label htmlFor="departureFrom">
                    Wylot od
                </label>

                <input id="departureFrom"
                    name="departureFrom"
                    type="date"
                    value={form.departureFrom}
                    onChange={handleChange}/>
            </div>

            <div className="form-field">
                <label htmlFor="departureTo">
                    Wylot do
                </label>

                <input id="departureTo"
                    name="departureTo"
                    type="date"
                    value={form.departureTo}
                    onChange={handleChange}/>
            </div>

            <div className="form-field">
                <label htmlFor="nights">
                    Liczba nocy
                </label>

                <input id="nights"
                    name="nights"
                    type="number"
                    min="1"
                    value={form.nights}
                    onChange={handleChange}/>
            </div>

            <div className="form-field">
                <label htmlFor="adults">
                    Dorośli
                </label>

                <input id="adults"
                    name="adults"
                    type="number"
                    min="1"
                    value={form.adults}
                    onChange={handleChange}/>
            </div>

            <div className="form-field">
                <label htmlFor="children">
                    Dzieci
                </label>

                <input id="children"
                    name="children"
                    type="number"
                    min="0"
                    value={form.children}
                    onChange={handleChange}/>
            </div>

            <button type="submit" className="search-button">
                <Search size={18} strokeWidth={2.3}/>
                Szukaj ofert
            </button>
        </form>
    )
}

export default SearchForm