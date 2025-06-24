import React from 'react';
import styled from 'styled-components';


// TODO: Implement global themes and import them here
interface ButtonProps extends React.HTMLProps<HTMLButtonElement> {
  backgroundcolor?: string;
  textcolor?: string;
}

const StyledButton = styled.button<ButtonProps>`
  background-color: ${props => props.backgroundcolor || '#555'};
  color: ${props => props.textcolor || '#fff'};
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-weight: bold;
  font-family: 'Lato', sans-serif;
  cursor: pointer;
  transition: background 0.2s;
  height: 2.5rem;
`;

const AuthButton: React.FC<ButtonProps> = ({ backgroundcolor, textcolor, children}) => (
  <StyledButton backgroundcolor={backgroundcolor} textcolor={textcolor} >
    {children}
  </StyledButton>
);

export default AuthButton;