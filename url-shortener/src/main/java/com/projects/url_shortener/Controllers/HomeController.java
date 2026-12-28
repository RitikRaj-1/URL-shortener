package com.projects.url_shortener.Controllers;

import com.projects.url_shortener.ApplicationProperties;
import com.projects.url_shortener.Entities.User;
import com.projects.url_shortener.models.CreateShortUrlCmd;
import com.projects.url_shortener.models.CreateShortUrlForm;
import com.projects.url_shortener.models.CreateUserDto;
import com.projects.url_shortener.models.Role;
import com.projects.url_shortener.models.ShortUrlDto;
import com.projects.url_shortener.service.ShortUrlService;
import com.projects.url_shortener.service.UserService;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class HomeController {


  @Autowired
  ShortUrlService shortUrlService;

  @Autowired
  UserService userService;

  private final ApplicationProperties applicationProperties;

  private final SecurityController securityController;

  private final String BASE_URL;

  private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

  public HomeController(ApplicationProperties applicationProperties, SecurityController securityController) {
    this.applicationProperties = applicationProperties;
    this.BASE_URL = applicationProperties.baseUrl();
    this.securityController = securityController;
  }

  @GetMapping({"/", "/login"})
  public String loginNew() {
    return "login";
  }

  @GetMapping("/home")
  public String index(Model model) {
    User currentUser = securityController.getCurrentUser();
    List<ShortUrlDto> shortUrlList = shortUrlService.findPublicUrls();
    model.addAttribute("shortUrlList", shortUrlList);
    model.addAttribute("baseUrl", BASE_URL);
    model.addAttribute("createShortUrlForm", new CreateShortUrlForm(""));
    model.addAttribute("roles", Role.values());
    model.addAttribute("createUser", new CreateUserDto());
    return "index";
  }

  @PostMapping("/shorten")
  public String shortenUrl(@ModelAttribute("createShortUrlForm") @Valid CreateShortUrlForm createShortUrlForm,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes,
                           Model model) {
    if (bindingResult.hasErrors()) {
      List<ShortUrlDto> shortUrlList = shortUrlService.findPublicUrls();
      model.addAttribute("shortUrlList", shortUrlList);
      model.addAttribute("baseUrl", BASE_URL);
      return "index";
    }
    try {
      CreateShortUrlCmd cmd = new CreateShortUrlCmd(createShortUrlForm.originalUrl());
      shortUrlService.createShortUrl(cmd);
      redirectAttributes.addFlashAttribute("successMessage", "Short Url has been created");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("errorMessage", "Failed to create short URL");
    }
    return "redirect:/home";
  }

  @GetMapping("/s/{shortKey}")
  public String rdirectToUrl(@PathVariable("shortKey") String shortkey, RedirectAttributes redirectAttributes) {
    try {
      ShortUrlDto shortUrlDto = shortUrlService.retrieveUrl(shortkey);
      if(shortUrlDto != null && StringUtils.isNotBlank(shortUrlDto.originalKey())) {
        return "redirect:" + shortUrlDto.originalKey();
      }
      else {
        return "redirect:/home";
      }
    } catch(Exception e) {
      logger.error("Url not found: " + e.getMessage());
      redirectAttributes.addFlashAttribute("errorMessage", "Failed to reach.");
      return "redirect:/home";
    }
  }

//  @GetMapping("/users/create")
//  public String login() {
//    return "login";
//  }

  @PostMapping("/users/create")
  public String createUser(@ModelAttribute("createUser") @Valid CreateUserDto createUserDto,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes,
                           Model model) {
    if (bindingResult.hasErrors()) {
      List<ShortUrlDto> shortUrlList = shortUrlService.findPublicUrls();
      model.addAttribute("shortUrlList", shortUrlList);
      model.addAttribute("baseUrl", BASE_URL);
      return "index";
    }
    try {
      CreateUserDto cmd = new CreateUserDto(createUserDto.getName(), createUserDto.getEmail(), createUserDto.getPassword(), createUserDto.getRole());
      userService.createUser(cmd);
      redirectAttributes.addFlashAttribute("successMessage", "User has been created");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("errorMessage", "Failed to create user");
    }
    return "redirect:/home";
  }
}
