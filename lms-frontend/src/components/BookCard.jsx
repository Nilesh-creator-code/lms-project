import React from 'react'
import { useAuth } from '../context/AuthContext'

const SAMPLE_BOOKS = [
  { title: 'Introduction to Algorithms', author: 'Cormen' },
  { title: 'Clean Code', author: 'Robert C. Martin' },
  { title: 'You Don\'t Know JS', author: 'Kyle Simpson' },
]

export default function BookList() {
  const { user, addRequest } = useAuth()

  function requestBook(book) {
    if (!user) return
    addRequest({ title: book.title, author: book.author, requestedBy: user.email })
    alert('Request submitted for ' + book.title)
  }

  return (
    <div className="book-list card">
      <h3>Available Books</h3>
      <ul>
        {SAMPLE_BOOKS.map((b) => (
          <li key={b.title}>
            <strong>{b.title}</strong> — {b.author}{' '}
            <button onClick={() => requestBook(b)}>Request</button>
          </li>
        ))}
      </ul>
    </div>
  )
}
