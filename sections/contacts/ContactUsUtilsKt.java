package com.moneyfarm.sections.contacts;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.contacts.ContactUsBookCallActivity;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: ContactUsUtils.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n\u001a$\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u001a.\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013\u001a(\u0010\u0016\u001a\u0004\u0018\u00010\n*\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013¨\u0006\u001b"}, d2 = {"onActivityResult", "", "context", "Landroid/content/Context;", "isGranted", "", "openChat", "Lkotlin/Function0;", "openContactsChromeTab", "uri", "Landroid/net/Uri;", "onEntryClick", "entry", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "onChatSelected", "showChatUnavailable", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "title", "", "message", "ctaCloseLabel", "enrichConsultantAppointmentUri", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "category", "reason", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsUtilsKt {
    public static final void onActivityResult(Context context, boolean z, final Function0<Unit> openChat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openChat, "openChat");
        if (!z) {
            PermissionUtils.INSTANCE.showRationaleForPostNotifications(context, new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsUtilsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onActivityResult$lambda$0;
                    onActivityResult$lambda$0 = ContactUsUtilsKt.onActivityResult$lambda$0(Function0.this);
                    return onActivityResult$lambda$0;
                }
            });
        } else {
            openChat.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityResult$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void openContactsChromeTab(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CommonUtils.INSTANCE.startUriCustomTab(context, uri, true, false, true, 60000L);
    }

    public static final void onEntryClick(Context context, ContactUsViewModel.Entry entry, Function0<Unit> onChatSelected) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(onChatSelected, "onChatSelected");
        if (entry instanceof ContactUsViewModel.Entry.ExistingAppointment) {
            return;
        }
        if (entry instanceof ContactUsViewModel.Entry.BookCall) {
            ContactUsViewModel.Entry.BookCall bookCall = (ContactUsViewModel.Entry.BookCall) entry;
            Uri consultantUri = bookCall.getConsultantUri();
            if (consultantUri != null) {
                openContactsChromeTab(context, consultantUri);
                return;
            } else {
                ContactUsBookCallActivity.Companion.launch$default(ContactUsBookCallActivity.INSTANCE, context, bookCall.getCategory(), bookCall.getReason(), false, 8, null);
                return;
            }
        }
        if (entry instanceof ContactUsViewModel.Entry.BookGroupSession) {
            openContactsChromeTab(context, ((ContactUsViewModel.Entry.BookGroupSession) entry).getUri());
            return;
        }
        if (entry instanceof ContactUsViewModel.Entry.Chat) {
            onChatSelected.invoke();
            return;
        }
        if (entry instanceof ContactUsViewModel.Entry.Email) {
            ContactUsViewModel.Entry.Email email = (ContactUsViewModel.Entry.Email) entry;
            CommonUtils.INSTANCE.startActivityEmail(context, email.getEmailAddress(), email.getEmailSubject(), email.getEmailBody());
        } else if (entry instanceof ContactUsViewModel.Entry.FAQs) {
            context.startActivity(new Intent("android.intent.action.VIEW", ((ContactUsViewModel.Entry.FAQs) entry).getFaqsUrl()));
        } else {
            if (!(entry instanceof ContactUsViewModel.Entry.Phone)) {
                throw new NoWhenBranchMatchedException();
            }
            CommonUtils.Companion.startActivityDial$default(CommonUtils.INSTANCE, context, ((ContactUsViewModel.Entry.Phone) entry).getPhoneNumber(), false, 4, null);
        }
    }

    public static final void showChatUnavailable(Context context, FragmentManager fragmentManager, String title, String message, String ctaCloseLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ctaCloseLabel, "ctaCloseLabel");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("comment-block-02"), null, 2, null).setHeader(title).setText(message);
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, ctaCloseLabel, ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.contacts.ContactUsUtilsKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    public static final Uri enrichConsultantAppointmentUri(Uri uri, UserEntity userEntity, String category, String str) {
        String str2;
        UserEntity.Contacts contacts;
        String phoneNumber;
        UserEntity.PersonalDetails personalDetails;
        String lastName;
        UserEntity.PersonalDetails personalDetails2;
        UserEntity.Contacts contacts2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(category, "category");
        Uri.Builder buildUpon = uri.buildUpon();
        String str3 = null;
        if (buildUpon == null) {
            return null;
        }
        buildUpon.appendPath(category);
        isNotAttached.addParam(buildUpon, "userExternalId", userEntity != null ? userEntity.getId() : null);
        if (userEntity != null && (contacts2 = userEntity.getContacts()) != null) {
            str3 = contacts2.getEmail();
        }
        isNotAttached.addParam(buildUpon, "email", str3);
        String str4 = "";
        if (userEntity == null || (personalDetails2 = userEntity.getPersonalDetails()) == null || (str2 = personalDetails2.getFirstName()) == null) {
            str2 = "";
        }
        if (userEntity != null && (personalDetails = userEntity.getPersonalDetails()) != null && (lastName = personalDetails.getLastName()) != null) {
            str4 = lastName;
        }
        isNotAttached.addParam(buildUpon, "name", str2 + StringUtils.SPACE + str4);
        isNotAttached.addParam(buildUpon, "reason", str);
        if (userEntity != null && (contacts = userEntity.getContacts()) != null && (phoneNumber = contacts.getPhoneNumber()) != null) {
            isNotAttached.addParam(buildUpon, "attendeePhoneNumber", phoneNumber);
            isNotAttached.addParam(buildUpon, FirebaseAnalytics.Param.LOCATION, "{\"value\":\"phone\",\"optionValue\":\"" + phoneNumber + "\"}");
        }
        return buildUpon.build();
    }
}
