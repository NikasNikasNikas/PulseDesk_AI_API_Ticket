import { useState, useEffect } from 'react'
import axios from 'axios'

function TicketsPage() {
    const [tickets, setTickets] = useState([])
    const [searchId, setSearchId] = useState('')
    const [foundTicket, setFoundTicket] = useState(null)
    const [error, setError] = useState('')

    useEffect(() => {
        fetchTickets()
    }, [])

    const fetchTickets = async () => {
        try {
            const response = await axios.get('/api/tickets')
            setTickets(response.data)
        } catch (error) {
            console.error('Error fetching tickets:', error)
        }
    }

    const handleSearch = async (e) => {
        e.preventDefault()
        if (!searchId) return

        setError('')
        setFoundTicket(null)

        try {
            const response = await axios.get(`/api/tickets/${searchId}`)
            setFoundTicket(response.data)
        } catch (error) {
            if (error.response?.status === 404) {
                setError(`Ticket ${searchId} not found`)
            } else {
                setError('Error searching for ticket')
            }
        }
    }

    const getPriorityClass = (priority) => {
        switch(priority) {
            case 'high': return 'priority-high'
            case 'medium': return 'priority-medium'
            case 'low': return 'priority-low'
            default: return ''
        }
    }

    return (
        <div>
            <h1>Ticket Management</h1>

            <div className="search-section">
                <h3>Search Ticket by ID</h3>
                <form onSubmit={handleSearch} className="search-form">
                    <input
                        type="number"
                        value={searchId}
                        onChange={(e) => setSearchId(e.target.value)}
                        placeholder="Enter ticket ID"
                    />
                    <button type="submit">Search</button>
                </form>

                {error && <div className="status-message error mt-2">{error}</div>}

                {foundTicket && (
                    <div className="ticket-detail">
                        <p><strong>Ticket {foundTicket.id}</strong></p>
                        <p><strong>Title:</strong> {foundTicket.title}</p>
                        <p><strong>Category:</strong> {foundTicket.category}</p>
                        <p><strong>Priority:</strong> <span className={getPriorityClass(foundTicket.priority)}>{foundTicket.priority}</span></p>
                        <p><strong>Summary:</strong> {foundTicket.summary}</p>
                        <p><strong>Source Comment ID:</strong> {foundTicket.sourceCommentId}</p>
                        <p><strong>Created:</strong> {new Date(foundTicket.createdAt).toLocaleString()}</p>
                    </div>
                )}
            </div>

            <h3>All Tickets</h3>
            {tickets.length === 0 ? (
                <p>No tickets created yet.</p>
            ) : (
                <table className="tickets-table">
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Title</th>
                        <th>Category</th>
                        <th>Priority</th>
                        <th>Summary</th>
                        <th>Source Comment</th>
                        <th>Created At</th>
                    </tr>
                    </thead>
                    <tbody>
                    {tickets.map(ticket => (
                        <tr key={ticket.id}>
                            <td>{ticket.id}</td>
                            <td>{ticket.title}</td>
                            <td>{ticket.category}</td>
                            <td className={getPriorityClass(ticket.priority)}>{ticket.priority}</td>
                            <td>{ticket.summary}</td>
                            <td>{ticket.sourceCommentId}</td>
                            <td>{new Date(ticket.createdAt).toLocaleString()}</td>
                        </tr>
                    ))}
                    </tbody>
                </table>
            )}
        </div>
    )
}

export default TicketsPage