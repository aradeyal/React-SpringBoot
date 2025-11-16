import React from 'react';
import DataFetcher from './components/DataFetcher';
import TokenWrapper from './components/TokenWrapper';

const App = () => {
  return (
    <div style={{padding:20}}>
      <h1>React + Spring Boot (JWT)</h1>
      <TokenWrapper>
        <DataFetcher />
      </TokenWrapper>
    </div>
  );
};

export default App;

