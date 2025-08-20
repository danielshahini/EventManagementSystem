package fhv.team11.project.ems.commons.controller.error.handler;

import fhv.team11.project.ems.commons.controller.error.RedirectionException;
import fhv.team11.project.ems.commons.validation.domain.error.BindingResultException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
@Slf4j
public class RedirectExceptionHandler implements HandleRedirectException {
}
