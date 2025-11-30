package com.moneyfarm.sections.signup.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreSignupAlertUiModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/signup/uimodel/PreSignupAlertUiModel;", "", "title", "", "subtitle", "linkLabel", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getLinkLabel", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getAction", "()Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PreSignupAlertUiModel {
    public static final int $stable = 8;
    private final SignupViewModel.SignUpAction action;
    private final String linkLabel;
    private final AlertStyle style;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ PreSignupAlertUiModel copy$default(PreSignupAlertUiModel preSignupAlertUiModel, String str, String str2, String str3, AlertStyle alertStyle, SignupViewModel.SignUpAction signUpAction, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preSignupAlertUiModel.title;
        }
        if ((i & 2) != 0) {
            str2 = preSignupAlertUiModel.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = preSignupAlertUiModel.linkLabel;
        }
        if ((i & 8) != 0) {
            alertStyle = preSignupAlertUiModel.style;
        }
        if ((i & 16) != 0) {
            signUpAction = preSignupAlertUiModel.action;
        }
        SignupViewModel.SignUpAction signUpAction2 = signUpAction;
        String str4 = str3;
        return preSignupAlertUiModel.copy(str, str2, str4, alertStyle, signUpAction2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLinkLabel() {
        return this.linkLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final AlertStyle getStyle() {
        return this.style;
    }

    /* renamed from: component5, reason: from getter */
    public final SignupViewModel.SignUpAction getAction() {
        return this.action;
    }

    public final PreSignupAlertUiModel copy(String title, String subtitle, String linkLabel, AlertStyle style, SignupViewModel.SignUpAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(linkLabel, "linkLabel");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(action, "action");
        return new PreSignupAlertUiModel(title, subtitle, linkLabel, style, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSignupAlertUiModel)) {
            return false;
        }
        PreSignupAlertUiModel preSignupAlertUiModel = (PreSignupAlertUiModel) other;
        return Intrinsics.areEqual(this.title, preSignupAlertUiModel.title) && Intrinsics.areEqual(this.subtitle, preSignupAlertUiModel.subtitle) && Intrinsics.areEqual(this.linkLabel, preSignupAlertUiModel.linkLabel) && Intrinsics.areEqual(this.style, preSignupAlertUiModel.style) && Intrinsics.areEqual(this.action, preSignupAlertUiModel.action);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.linkLabel.hashCode()) * 31) + this.style.hashCode()) * 31) + this.action.hashCode();
    }

    public String toString() {
        return "PreSignupAlertUiModel(title=" + this.title + ", subtitle=" + this.subtitle + ", linkLabel=" + this.linkLabel + ", style=" + this.style + ", action=" + this.action + ")";
    }

    public PreSignupAlertUiModel(String title, String subtitle, String linkLabel, AlertStyle style, SignupViewModel.SignUpAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(linkLabel, "linkLabel");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(action, "action");
        this.title = title;
        this.subtitle = subtitle;
        this.linkLabel = linkLabel;
        this.style = style;
        this.action = action;
    }

    public final SignupViewModel.SignUpAction getAction() {
        return this.action;
    }

    public final String getLinkLabel() {
        return this.linkLabel;
    }

    public final AlertStyle getStyle() {
        return this.style;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
