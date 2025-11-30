package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionIntent.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getTrackingData", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$PensionFctJourneySelected;", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AddPensionIntentKt {
    public static final TrackableEvent.PensionFctJourneySelected getTrackingData(AddPensionIntent addPensionIntent) {
        Intrinsics.checkNotNullParameter(addPensionIntent, "<this>");
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.AddAnotherFctRequest.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("review-add-transfer-link", "add transfer link on review");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.BackToDashboard.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("employer-unknown-back-to-dashboard-cta", "back to dashboard CTA on employer unknown");
        }
        if (addPensionIntent instanceof AddPensionIntent.CancelRequest) {
            return new TrackableEvent.PensionFctJourneySelected("review-cancel-link", "cancel link on review");
        }
        if (addPensionIntent instanceof AddPensionIntent.EditRequest) {
            return new TrackableEvent.PensionFctJourneySelected("review-edit-link", "cancel link on review");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.ConfirmFctRequests.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("review-continue-cta", "continue CTA on review");
        }
        if (addPensionIntent instanceof AddPensionIntent.EmployerCurrentContributionSave) {
            return new TrackableEvent.PensionFctJourneySelected("contributing-continue-cta", "continue CTA on contributing");
        }
        if (addPensionIntent instanceof AddPensionIntent.EmployerIndustrySave) {
            return new TrackableEvent.PensionFctJourneySelected("employment-industry-continue-cta", "continue CTA on employment industry");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.EmployerIndustrySkip.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("employment-industry-skip-cta", "skip CTA on employment industry");
        }
        if (addPensionIntent instanceof AddPensionIntent.EmployerLocationSave) {
            return new TrackableEvent.PensionFctJourneySelected("employment-location-continue-cta", "continue CTA on employment location");
        }
        if (addPensionIntent instanceof AddPensionIntent.EmployerNameSave) {
            return new TrackableEvent.PensionFctJourneySelected("employer-name-continue-cta", "continue CTA on employer name");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.EmployerNameUnknown.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("employer-name-unknown-link", "unknown link on employer name");
        }
        if (addPensionIntent instanceof AddPensionIntent.EmploymentTimeSave) {
            return new TrackableEvent.PensionFctJourneySelected("employment-dates-continue-cta", "continue CTA on employment dates");
        }
        if (addPensionIntent instanceof AddPensionIntent.PensionEstimatedValueSave) {
            return new TrackableEvent.PensionFctJourneySelected("amount-continue-cta", "continue CTA on amount");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.PensionEstimatedValueSkip.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("amount-skip-cta", "skip CTA on amount");
        }
        if (addPensionIntent instanceof AddPensionIntent.PensionOldProviderSave) {
            return new TrackableEvent.PensionFctJourneySelected("old-employer-continue-cta", "continue CTA on old employer");
        }
        if (addPensionIntent instanceof AddPensionIntent.PensionPolicyNumberSave) {
            return new TrackableEvent.PensionFctJourneySelected("policy-continue-cta", "the continue CTA on policy");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.PensionPolicyNumberSkip.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("policy-skip-cta", "the skip CTA on policy");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.PensionProviderManual.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("pension-provider-add-manually-cta", "the add manually CTA on pension provider");
        }
        if (addPensionIntent instanceof AddPensionIntent.PensionProviderManualSave) {
            return new TrackableEvent.PensionFctJourneySelected("manual-pension-provider-continue-cta", "continue CTA on manual pension provider");
        }
        if (addPensionIntent instanceof AddPensionIntent.PensionProviderSave) {
            return new TrackableEvent.PensionFctJourneySelected("pension-provider-continue-cta", "continue CTA on pension provider");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.PensionProviderSkip.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("pension-provider-unknown-link", "unknown link on pension provider");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.ShowSignatureBottomSheet.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("review-sign-cta", "sign CTA on review");
        }
        if (addPensionIntent instanceof AddPensionIntent.TermsAccepted) {
            return new TrackableEvent.PensionFctJourneySelected("review-authorisation-card", "authorisation card on review");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.ConfirmedFctRequestGoToSipp.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("confirmation-create-pension", "create pension CTA on confirmation");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.ConfirmedFctRequestBackToDashboard.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("confirmation-go-to-dashboard-cta", "go to dashboard CTA on confirmation");
        }
        if (Intrinsics.areEqual(addPensionIntent, AddPensionIntent.ConfirmedFctRequestAddNewRequest.INSTANCE)) {
            return new TrackableEvent.PensionFctJourneySelected("confirmation-add-transfer-cta", "add transfer CTA on confirmation");
        }
        return null;
    }
}
