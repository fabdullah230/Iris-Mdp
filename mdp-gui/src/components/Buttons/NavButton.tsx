import React from 'react';
import styled from 'styled-components';

interface ButtonProps extends React.HTMLProps<HTMLButtonElement> {
  backgroundcolor?: string;
  textcolor?: string;
  padding?: string; 
}

const StyledButton = styled.button<ButtonProps>`
  background-color: ${props => props.backgroundcolor || '#131722'};
  color: ${props => props.textcolor || '#fff'};
  border: solid 0.25px #d3d3d3;

  padding: ${props => props.padding || '8px 16px'};
  border-radius: 3px;

  font-weight: 520;
  cursor: pointer;
  transition: background 0.2s;
  font-size: 14px;

`;

const NavButton: React.FC<ButtonProps> = ({
  backgroundcolor, 
  textcolor,
  padding,
  children
}) => (
  <StyledButton
    backgroundcolor={backgroundcolor}
    textcolor={textcolor}
    padding={padding}
  >
    {children}
  </StyledButton>
)

export default NavButton;