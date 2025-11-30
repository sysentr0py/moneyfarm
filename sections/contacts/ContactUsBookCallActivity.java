package com.moneyfarm.sections.contacts;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.sections.contacts.phoneAppointment.AbsFragment;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContactUsBookCallActivity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBookCallActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ContactUsBookCallFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsBookCallActivity extends MfAbsPinActivity {
    public static final String EXTRA_APPOINTMENT_CATEGORY = "EXTRA_APPOINTMENT_CATEGORY";
    public static final String EXTRA_APPOINTMENT_REASON = "EXTRA_APPOINTMENT_REASON";
    public static final String EXTRA_FORCE_EDIT = "EXTRA_FORCE_EDIT";
    private AbsPagerWrapperFragment fragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ContactUsBookCallActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBookCallActivity$Companion;", "", "<init>", "()V", ContactUsBookCallActivity.EXTRA_FORCE_EDIT, "", ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY, ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON, "launch", "", "context", "Landroid/content/Context;", "appointmentCategory", "appointmentReason", "forceEdit", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            companion.launch(context, str, str2, z);
        }

        public final void launch(Context context, String appointmentCategory, String appointmentReason, boolean forceEdit) {
            Intrinsics.checkNotNullParameter(appointmentCategory, "appointmentCategory");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ContactUsBookCallActivity.class).putExtra(ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY, appointmentCategory).putExtra(ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON, appointmentReason).putExtra(ContactUsBookCallActivity.EXTRA_FORCE_EDIT, forceEdit));
            }
        }
    }

    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsBookCallActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = ContactUsBookCallActivity.onCreate$lambda$0(ContactUsBookCallActivity.this, (OnBackPressedCallback) obj);
                return onCreate$lambda$0;
            }
        });
        ContactUsBookCallFragment.Companion companion = ContactUsBookCallFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(EXTRA_APPOINTMENT_CATEGORY);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.fragment = companion.newInstance(stringExtra, getIntent().getStringExtra(EXTRA_APPOINTMENT_REASON), getIntent().getBooleanExtra(EXTRA_FORCE_EDIT, false));
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        AbsPagerWrapperFragment absPagerWrapperFragment = this.fragment;
        Intrinsics.checkNotNull(absPagerWrapperFragment);
        beginTransaction.replace(i, absPagerWrapperFragment).commitAllowingStateLoss();
    }

    public static final Unit onCreate$lambda$0(ContactUsBookCallActivity contactUsBookCallActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        AbsPagerWrapperFragment absPagerWrapperFragment = contactUsBookCallActivity.fragment;
        if (absPagerWrapperFragment != null && absPagerWrapperFragment.canGoBack()) {
            return Unit.INSTANCE;
        }
        addCallback.setEnabled(false);
        contactUsBookCallActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* compiled from: ContactUsBookCallActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBookCallActivity$ContactUsBookCallFragment;", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setupPages", "", "onFinished", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ContactUsBookCallFragment extends AbsPagerWrapperFragment {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: ContactUsBookCallActivity.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBookCallActivity$ContactUsBookCallFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/contacts/ContactUsBookCallActivity$ContactUsBookCallFragment;", "appointmentCategory", "", "appointmentReason", "forceEdit", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ContactUsBookCallFragment newInstance(String appointmentCategory, String appointmentReason, boolean forceEdit) {
                Intrinsics.checkNotNullParameter(appointmentCategory, "appointmentCategory");
                ContactUsBookCallFragment contactUsBookCallFragment = new ContactUsBookCallFragment();
                contactUsBookCallFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY, appointmentCategory), TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON, appointmentReason), TuplesKt.to(ContactUsBookCallActivity.EXTRA_FORCE_EDIT, Boolean.valueOf(forceEdit))));
                return contactUsBookCallFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void setupPages() {
            getPages().clear();
            getPages().add(AbsFragment.Page.StarterPage);
        }

        @Override // com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void onFinished() {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
