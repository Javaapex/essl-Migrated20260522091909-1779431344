```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private MessageFactory messageFactory;

    @Mock
    private SOAPConnection soapConnection;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(messageFactory.createMessage()).thenReturn(SOAPMessage.class);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";
        when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(SOAPMessage.class);

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertEquals(SOAPMessage.class, response.getClass());
    }

    @Test
    public void testCallSoapNullFromDates() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapEmptyToDates() {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage request = soapClient.buildRequest(fromDate, toDate);

        // Assert
        assertEquals(SOAPMessage.class, request.getClass());
    }

    @Test
    public void testBuildRequestNullFromDates() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestEmptyToDates() {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}
```