import React, { useState, useEffect } from 'react';
import contentService from '../services/contentService';

function FreeContentPage() {
  const [content, setContent] = useState('');

  useEffect(() => {
    contentService.getFreeContent().then(
      (response) => {
        setContent(response.data);
      },
      (error) => {
        setContent('Could not load free content.');
      }
    );
  }, []);

  return (
    <div>
      <h2>Free Content</h2>
      <p>{content}</p>
    </div>
  );
}

export default FreeContentPage;