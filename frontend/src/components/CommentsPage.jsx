import { useState, useEffect } from 'react'
import axios from 'axios'

function CommentsPage() {
    const [comments, setComments] = useState([])
    const [newComment, setNewComment] = useState({ text: '', channel: 'web form' })
    const [loading, setLoading] = useState(false)
    const [submitStatus, setSubmitStatus] = useState('')

    useEffect(() => {
        fetchComments()
    }, [])

    const fetchComments = async () => {
        try {
            const response = await axios.get('/api/comments')
            setComments(response.data)
        } catch (error) {
            console.error('Error fetching comments:', error)
        }
    }

    const handleSubmit = async (e) => {
        e.preventDefault()
        if (!newComment.text.trim()) {
            alert('Please enter a comment')
            return
        }

        setLoading(true)
        setSubmitStatus('Submitting and analyzing...')

        try {
            const response = await axios.post('/api/comments', newComment)
            setSubmitStatus(`Comment #${response.data.id} submitted! AI analysis complete.`)
            setNewComment({ text: '', channel: 'web form' })
            fetchComments()
            setTimeout(() => setSubmitStatus(''), 3000)
        } catch (error) {
            console.error('Error submitting comment:', error)
            setSubmitStatus('Error submitting comment')
        } finally {
            setLoading(false)
        }
    }

    const getStatusClass = () => {
        if (!submitStatus) return ''
        return submitStatus.includes('Error') ? 'error' : 'success'
    }

    return (
        <div>
            <h1>Leave a Comment</h1>

            <div className="form-container">
                <form onSubmit={handleSubmit}>
                    <div className="form-group">
                        <label>Comment:</label>
                        <textarea
                            value={newComment.text}
                            onChange={(e) => setNewComment({ ...newComment, text: e.target.value })}
                            placeholder="Your feedback..."
                            rows="4"
                            disabled={loading}
                        />
                    </div>

                    <div className="form-group">
                        <label>Channel:</label>
                        <input
                            type="text"
                            value={newComment.channel}
                            onChange={(e) => setNewComment({ ...newComment, channel: e.target.value })}
                            placeholder="web form, app review, etc."
                            disabled={loading}
                        />
                    </div>

                    <button type="submit" disabled={loading}>
                        {loading ? 'Processing...' : 'Submit Comment'}
                    </button>

                    {submitStatus && (
                        <div className={`status-message ${getStatusClass()}`}>
                            {submitStatus}
                        </div>
                    )}
                </form>
            </div>

            <h1>All Comments</h1>
            {comments.length === 0 ? (
                <p>No comments yet.</p>
            ) : (
                <table className="comments-table">
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Channel</th>
                        <th>Comment</th>
                        <th>Created At</th>
                    </tr>
                    </thead>
                    <tbody>
                    {comments.map(comment => (
                        <tr key={comment.id}>
                            <td>{comment.id}</td>
                            <td>{comment.channel}</td>
                            <td>{comment.text}</td>
                            <td>{new Date(comment.createdAt).toLocaleString()}</td>
                        </tr>
                    ))}
                    </tbody>
                </table>
            )}
        </div>
    )
}

export default CommentsPage