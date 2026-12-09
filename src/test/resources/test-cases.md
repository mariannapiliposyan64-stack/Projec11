# Test Cases

Automated API and UI test cases mapped to their TestNG methods.

## Running UI tests

```powershell
mvn -Pui-tests test
```

Chrome headless is the default. Override the browser, headless mode, or target URL with `-Dui.browser=edge`, `-Dui.headless=false`, or `-Dui.baseUrl=https://your-test-site/`.

| ID | Test class | Automation method | Type | Scenario | Expected result |
| --- | --- | --- | --- | --- | --- |
| TC-BRAND-001 | BrandApiTest | testGetAllBrandsPositive | Positive | Retrieve all brands | HTTP 200; non-empty brand list with id name and slug |
| TC-BRAND-002 | BrandApiTest | testCreateBrandPositive | Positive | Create a brand with a unique name and slug | HTTP 201; response contains the created brand id name and slug |
| TC-BRAND-003 | BrandApiTest | testCreateDuplicateBrandNegative | Negative | Create a brand using an existing slug | HTTP 409 or 422; error response is returned |
| TC-BRAND-004 | BrandApiTest | testCreateBrandEmptyFieldsNegative | Negative | Create a brand with empty name and slug | HTTP 422 |
| TC-BRAND-005 | BrandApiTest | testGetBrandByIdPositive | Positive | Retrieve a previously created brand by id | HTTP 200; returned id and slug match the created brand |
| TC-BRAND-006 | BrandApiTest | testGetBrandByIdNotFoundNegative | Negative | Retrieve a brand using an unknown id | HTTP 404; response contains an error message |
| TC-BRAND-007 | BrandApiTest | testUpdateBrandPutPositive | Positive | Replace an existing brand using PUT | HTTP 200; a follow-up GET returns the updated name and slug |
| TC-BRAND-008 | BrandApiTest | testPatchBrandPositive | Positive | Partially update an existing brand using PATCH | HTTP 200; a follow-up GET returns the changed name and preserves the slug |
| TC-BRAND-009 | BrandApiTest | testSearchBrandsPositive | Positive | Search brands using a matching query | HTTP 200; matching brands are returned |
| TC-BRAND-010 | BrandApiTest | testSearchBrandsNoMatchNegative | Negative | Search brands using a query with no matches | HTTP 200 with an empty list or HTTP 404 |
| TC-BRAND-011 | BrandApiTest | testDeleteBrandUnauthorizedNegative | Negative | Delete a brand without an admin token | HTTP 401; response contains an error message |
| TC-CART-001 | CartApiTest | testCreateCartPositive | Positive | Create an empty cart | HTTP 201; response contains a cart id |
| TC-CART-002 | CartApiTest | testAddItemToCartPositive | Positive | Add an in-stock product to a created cart | HTTP 200; response confirms the item was added |
| TC-CART-003 | CartApiTest | testAddItemToNonExistentCartNegative | Negative | Add a product to a cart that does not exist | HTTP 404 |
| TC-CART-004 | CartApiTest | testAddInvalidQuantityToCartNegative | Negative | Add a product using a negative quantity | HTTP 400 or 422 |
| TC-CART-005 | CartApiTest | testGetCartPositiveAndNotFoundNegative | Mixed | Retrieve an existing cart and then an invalid cart | Existing cart returns HTTP 200 and links the cart item and product ids; invalid cart returns HTTP 404 |
| TC-CART-006 | CartApiTest | testUpdateCartQuantityPositive | Positive | Update the quantity of a cart item | Follow-up GET confirms the product remains linked and quantity is updated |
| TC-CART-007 | CartApiTest | testDeleteProductFromCartPositiveAndDeleteCartPositive | Positive | Remove a product and then delete its cart | Both deletes return HTTP 204; retrieving the deleted cart returns HTTP 404 |
| TC-CATEGORY-001 | CategoryApiTest | testGetCategoriesAndTreePositive | Positive | Retrieve categories and category trees | HTTP 200 for category list and trees; responses are non-empty |
| TC-CATEGORY-002 | CategoryApiTest | testGetCategoryTreeNotFoundNegative | Negative | Retrieve a category tree using an unknown category id | HTTP 404 |
| TC-CATEGORY-003 | CategoryApiTest | testCreateCategoryPositive | Positive | Create a category with a unique slug | HTTP 201; created category has an id and expected slug |
| TC-CATEGORY-004 | CategoryApiTest | testCreateDuplicateCategoryNegative | Negative | Create a category using an existing slug | HTTP 409 or 422 |
| TC-CATEGORY-005 | CategoryApiTest | testCreateInvalidCategoryNegative | Negative | Create a category with empty fields and an invalid parent | HTTP 422 |
| TC-CATEGORY-006 | CategoryApiTest | testUpdateAndPatchCategoryPositive | Positive | Update and partially update an existing category | Both requests return HTTP 200; follow-up category lists contain the changed name and slug |
| TC-CATEGORY-007 | CategoryApiTest | testSearchCategoryPositiveAndNegative | Mixed | Search categories with matching and non-matching queries | Matching query returns HTTP 200 with results; no-match query returns HTTP 200 with an empty list or HTTP 404 |
| TC-CATEGORY-008 | CategoryApiTest | testDeleteCategoryUnauthorizedNegative | Negative | Delete a category without an admin token | HTTP 401; response contains an error message |
| TC-CONTACT-001 | ContactApiTest | testSendGuestContactMessagePositive | Positive | Submit a contact message as a guest | HTTP 200; response has an id and NEW status |
| TC-CONTACT-002 | ContactApiTest | testSendAuthenticatedContactMessagePositive | Positive | Submit a contact message as an authenticated user | HTTP 200; response has an id and the authenticated user can retrieve messages |
| TC-CONTACT-003 | ContactApiTest | testSendContactMessageValidationNegative | Negative | Submit a contact message with missing fields and oversized content | HTTP 400 or 422 |
| TC-CONTACT-004 | ContactApiTest | testGetMessagesAndStatusUnauthorizedNegative | Negative | List retrieve and change message status without authentication | Each request returns HTTP 401 |
| TC-FAVORITE-001 | FavoriteApiTest | testFavoritesUnauthorizedNegative | Negative | List or add favorites without authentication | Both requests return HTTP 401 |
| TC-FAVORITE-002 | FavoriteApiTest | testAddFavoritePositive | Positive | Add an in-stock product to the authenticated user's favorites | HTTP 200 or 201; response contains favorite id and matching product id |
| TC-FAVORITE-003 | FavoriteApiTest | testAddDuplicateFavoriteNegative | Negative | Add the same product to favorites twice | HTTP 409 or 422 |
| TC-FAVORITE-004 | FavoriteApiTest | testGetFavoritesAndSpecificFavoritePositive | Positive | List favorites and retrieve one favorite by id | Both requests return HTTP 200; favorite and nested product ids match the selected product |
| TC-FAVORITE-005 | FavoriteApiTest | testDeleteFavoritePositiveAndNotFoundNegative | Mixed | Delete a favorite and retrieve it afterwards | Delete returns HTTP 204; subsequent retrieval returns HTTP 404 |
| TC-MISC-001 | ImagePostcodeReportTotpStreamApiTest | testGetImagesPositive | Positive | Retrieve product images | HTTP 200; image list is non-empty and includes a filename |
| TC-MISC-002 | ImagePostcodeReportTotpStreamApiTest | testPostcodeLookupPositiveAndMissingParamsNegative | Mixed | Look up a valid Dutch postcode and submit a request without required parameters | Valid lookup returns HTTP 200 with city and street; missing parameters return HTTP 422 |
| TC-MISC-003 | ImagePostcodeReportTotpStreamApiTest | testAdminReportsUnauthorizedAndCustomerDeniedNegative | Negative | Access admin reports anonymously and as a customer | Anonymous report requests return HTTP 401; customer access is denied with HTTP 401 or 403 |
| TC-MISC-004 | ImagePostcodeReportTotpStreamApiTest | testTotpSetupPositiveAndInvalidVerifyNegative | Mixed | Set up TOTP as a customer and verify an invalid code | Unauthenticated setup returns HTTP 401; authenticated setup returns secret and QR URL; invalid code returns HTTP 400 |
| TC-MISC-005 | ImagePostcodeReportTotpStreamApiTest | testSalesStreamSsePositive | Positive | Open the sales server-sent event stream | HTTP 200; response contains an SSE open event or data |
| TC-MISC-006 | ImagePostcodeReportTotpStreamApiTest | testMethodNotAllowedNegative | Negative | Send DELETE to the brands collection endpoint | HTTP 405; response contains an error message |
| TC-INVOICE-001 | InvoiceAndPaymentApiTest | testPaymentCheckPositiveAndNegative | Mixed | Validate a credit-card payment and submit an empty payment request | Valid request returns HTTP 200 with a message; empty request returns HTTP 400 422 or 200 as accepted by the current API contract |
| TC-INVOICE-002 | InvoiceAndPaymentApiTest | testCreateGuestInvoicePositiveAndInvalidEmailNegative | Mixed | Create a guest invoice and submit an invalid guest email | Valid request returns HTTP 200 or 201 with an invoice number; invalid email returns HTTP 422 |
| TC-INVOICE-003 | InvoiceAndPaymentApiTest | testAuthenticatedInvoiceLifecyclePositiveAndNegative | Mixed | Create and retrieve an authenticated invoice; check unauthenticated access invalid invoice status and invoice update | Invoice lines link back to the invoice and corresponding product; successful updates are verified with a follow-up GET; other lifecycle checks return their expected status |
| TC-PRODUCT-001 | ProductApiTest | testGetProductsPaginatedPositive | Positive | Retrieve the first page of products sorted by price | HTTP 200; current page is 1 and product data contains required fields |
| TC-PRODUCT-002 | ProductApiTest | testGetProductDetailsAndRelatedPositive | Positive | Retrieve product details and related products | Both requests return HTTP 200; product id matches and related products response is valid |
| TC-PRODUCT-003 | ProductApiTest | testGetProductNotFoundNegative | Negative | Retrieve a product using an unknown id | HTTP 404; response contains an error message |
| TC-PRODUCT-004 | ProductApiTest | testSearchProductsPositiveAndNegative | Mixed | Search products with a matching query and a query with no results | Both requests return HTTP 200; matching query has results and no-match query has an empty list |
| TC-PRODUCT-005 | ProductApiTest | testCreateAndUpdateProductPositive | Positive | Create a product linked to a brand category and image then update its price | Follow-up GET confirms all linked object ids and the updated price |
| TC-PRODUCT-006 | ProductApiTest | testCreateProductInvalidPayloadNegative | Negative | Create a product with an empty name and negative price | HTTP 422 |
| TC-PRODUCT-007 | ProductApiTest | testDeleteProductUnauthorizedNegative | Negative | Delete a product without an admin token | HTTP 401 |
| TC-PRODUCT-008 | ProductApiTest | testProductSpecsReadAndUnauthorizedWriteNegative | Mixed | Read product specifications and attempt to write without authorization | Specification reads return HTTP 200; unauthenticated write returns HTTP 401 |
| TC-AUTH-001 | UserAndAuthApiTest | testRegisterUserPositive | Positive | Register a user with valid profile details | HTTP 201; response email matches and user id is present |
| TC-AUTH-002 | UserAndAuthApiTest | testRegisterDuplicateEmailNegative | Negative | Register a second user using an existing email | HTTP 409 or 422 |
| TC-AUTH-003 | UserAndAuthApiTest | testRegisterWeakPasswordAndInvalidDobNegative | Negative | Register using a weak password and invalid date of birth | HTTP 422 |
| TC-AUTH-004 | UserAndAuthApiTest | testLoginPositiveAndWrongPasswordNegative | Mixed | Attempt login with a wrong password and then valid credentials | Wrong password returns HTTP 401; valid login returns HTTP 200 with a bearer access token |
| TC-AUTH-005 | UserAndAuthApiTest | testGetMeAndUserByIdPositiveAndUnauthorizedNegative | Mixed | Retrieve the current user without and with authentication and retrieve user by id | Unauthenticated request returns HTTP 401; authenticated requests return HTTP 200 and matching user data |
| TC-AUTH-006 | UserAndAuthApiTest | testUpdateUserAndRefreshTokenPositive | Positive | Update the authenticated user's profile and refresh the access token | Follow-up GET returns the updated name and address; refresh returns a token |
| TC-AUTH-007 | UserAndAuthApiTest | testChangePasswordPositiveAndMismatchNegative | Mixed | Change password with mismatched confirmation and then matching values | Mismatch returns HTTP 400 or 422; valid change returns HTTP 200 and reports success |
| TC-AUTH-008 | UserAndAuthApiTest | testAdminEndpointsDeniedForCustomerNegative | Negative | List users and delete a user using a customer token | Both requests return HTTP 401 or 403 |
| TC-AUTH-009 | UserAndAuthApiTest | testForgotPasswordAndLogoutPositiveAndAfterLogoutNegative | Mixed | Request password reset then log out and reuse the invalidated token | Forgot-password and logout return HTTP 200; token reuse returns HTTP 401 |

## UI and responsive design

| ID | Test class | Automation method | Type | Scenario | Expected result |
| --- | --- | --- | --- | --- | --- |
| TC-UI-001 | HomePageUiTest | homePageShowsPrimaryNavigation | UI | Open the home page and inspect its primary navigation | Home categories contact and sign-in navigation items are visible |
| TC-UI-002 | HomePageUiTest | contactNavigationOpensContactRoute | UI | Navigate to the contact page using the primary navigation | Browser navigates to the contact route |
| TC-UI-003 | HomePageUiTest | homePageHasResponsiveViewportMetadata | Design | Inspect the home page viewport metadata | Viewport is configured to scale to device width |
| TC-UI-004 | HomePageUiTest | homePageHasNoHorizontalOverflowOnDesktopOrMobile | Responsive design | Inspect the home page at desktop and mobile viewport sizes | Neither viewport has horizontal page overflow |
