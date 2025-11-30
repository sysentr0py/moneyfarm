package com.moneyfarm.sections.signup.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreSignupEntryUiModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/signup/uimodel/PreSignupEntryUiModel;", "", "icon", "Lcom/moneyfarm/ds/components/models/Illustration;", "title", "", "subtitle", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "(Lcom/moneyfarm/ds/components/models/Illustration;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;)V", "getIcon", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getTags", "()Ljava/util/List;", "getAction", "()Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PreSignupEntryUiModel {
    public static final int $stable = 8;
    private final SignupViewModel.SignUpAction action;
    private final Illustration icon;
    private final String subtitle;
    private final List<Tag> tags;
    private final String title;

    public static /* synthetic */ PreSignupEntryUiModel copy$default(PreSignupEntryUiModel preSignupEntryUiModel, Illustration illustration, String str, String str2, List list, SignupViewModel.SignUpAction signUpAction, int i, Object obj) {
        if ((i & 1) != 0) {
            illustration = preSignupEntryUiModel.icon;
        }
        if ((i & 2) != 0) {
            str = preSignupEntryUiModel.title;
        }
        if ((i & 4) != 0) {
            str2 = preSignupEntryUiModel.subtitle;
        }
        if ((i & 8) != 0) {
            list = preSignupEntryUiModel.tags;
        }
        if ((i & 16) != 0) {
            signUpAction = preSignupEntryUiModel.action;
        }
        SignupViewModel.SignUpAction signUpAction2 = signUpAction;
        String str3 = str2;
        return preSignupEntryUiModel.copy(illustration, str, str3, list, signUpAction2);
    }

    /* renamed from: component1, reason: from getter */
    public final Illustration getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<Tag> component4() {
        return this.tags;
    }

    /* renamed from: component5, reason: from getter */
    public final SignupViewModel.SignUpAction getAction() {
        return this.action;
    }

    public final PreSignupEntryUiModel copy(Illustration icon, String title, String subtitle, List<Tag> tags, SignupViewModel.SignUpAction action) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(action, "action");
        return new PreSignupEntryUiModel(icon, title, subtitle, tags, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSignupEntryUiModel)) {
            return false;
        }
        PreSignupEntryUiModel preSignupEntryUiModel = (PreSignupEntryUiModel) other;
        return Intrinsics.areEqual(this.icon, preSignupEntryUiModel.icon) && Intrinsics.areEqual(this.title, preSignupEntryUiModel.title) && Intrinsics.areEqual(this.subtitle, preSignupEntryUiModel.subtitle) && Intrinsics.areEqual(this.tags, preSignupEntryUiModel.tags) && Intrinsics.areEqual(this.action, preSignupEntryUiModel.action);
    }

    public int hashCode() {
        int hashCode = ((this.icon.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.subtitle;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tags.hashCode()) * 31) + this.action.hashCode();
    }

    public String toString() {
        return "PreSignupEntryUiModel(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", tags=" + this.tags + ", action=" + this.action + ")";
    }

    public PreSignupEntryUiModel(Illustration icon, String title, String str, List<Tag> tags, SignupViewModel.SignUpAction action) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(action, "action");
        this.icon = icon;
        this.title = title;
        this.subtitle = str;
        this.tags = tags;
        this.action = action;
    }

    public /* synthetic */ PreSignupEntryUiModel(Illustration illustration, String str, String str2, List list, SignupViewModel.SignUpAction signUpAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(illustration, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list, signUpAction);
    }

    public final SignupViewModel.SignUpAction getAction() {
        return this.action;
    }

    public final Illustration getIcon() {
        return this.icon;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }
}
