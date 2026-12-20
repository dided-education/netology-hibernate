package persons.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/methods")
public class MethodsController {

    @GetMapping("/read")
    @Secured("ROLE_READ")
    public String read() {
        return "Read";
    }

    @GetMapping("/write")
    @RolesAllowed("WRITE")
    public String write() {
        return "Write";
    }

    @GetMapping("/change")
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    public String change() {
        return "Write or delete";
    }

    @GetMapping("/me")
    @PreAuthorize("#username == authentication.name")
    public String me(
            @P("username") @RequestParam("username") String username
    ) {
        return "Hello, " + username;
    }
}
