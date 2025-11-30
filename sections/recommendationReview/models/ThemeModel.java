package com.moneyfarm.sections.recommendationReview.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.Tag;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/ThemeModel;", "Ljava/io/Serializable;", "id", "", "label", "illustration", "", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", Constants.ENABLE_DISABLE, "", "cta", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "onCardClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;ZLcom/moneyfarm/ds/composables/models/ButtonSimpleModel;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getLabel", "getIllustration", "()I", "getTags", "()Ljava/util/List;", "()Z", "getCta", "()Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ThemeModel implements Serializable {
    public static final int $stable = 8;
    private final ButtonSimpleModel cta;
    private final String id;
    private final int illustration;
    private final boolean isEnabled;
    private final String label;
    private final Function0<Unit> onCardClick;
    private final List<Tag> tags;

    public static /* synthetic */ ThemeModel copy$default(ThemeModel themeModel, String str, String str2, int i, List list, boolean z, ButtonSimpleModel buttonSimpleModel, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = themeModel.id;
        }
        if ((i2 & 2) != 0) {
            str2 = themeModel.label;
        }
        if ((i2 & 4) != 0) {
            i = themeModel.illustration;
        }
        if ((i2 & 8) != 0) {
            list = themeModel.tags;
        }
        if ((i2 & 16) != 0) {
            z = themeModel.isEnabled;
        }
        if ((i2 & 32) != 0) {
            buttonSimpleModel = themeModel.cta;
        }
        if ((i2 & 64) != 0) {
            function0 = themeModel.onCardClick;
        }
        ButtonSimpleModel buttonSimpleModel2 = buttonSimpleModel;
        Function0 function02 = function0;
        boolean z2 = z;
        int i3 = i;
        return themeModel.copy(str, str2, i3, list, z2, buttonSimpleModel2, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIllustration() {
        return this.illustration;
    }

    public final List<Tag> component4() {
        return this.tags;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: component6, reason: from getter */
    public final ButtonSimpleModel getCta() {
        return this.cta;
    }

    public final Function0<Unit> component7() {
        return this.onCardClick;
    }

    public final ThemeModel copy(String id, String label, int illustration, List<Tag> tags, boolean isEnabled, ButtonSimpleModel cta, Function0<Unit> onCardClick) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new ThemeModel(id, label, illustration, tags, isEnabled, cta, onCardClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeModel)) {
            return false;
        }
        ThemeModel themeModel = (ThemeModel) other;
        return Intrinsics.areEqual(this.id, themeModel.id) && Intrinsics.areEqual(this.label, themeModel.label) && this.illustration == themeModel.illustration && Intrinsics.areEqual(this.tags, themeModel.tags) && this.isEnabled == themeModel.isEnabled && Intrinsics.areEqual(this.cta, themeModel.cta) && Intrinsics.areEqual(this.onCardClick, themeModel.onCardClick);
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.illustration)) * 31) + this.tags.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        ButtonSimpleModel buttonSimpleModel = this.cta;
        int hashCode2 = (hashCode + (buttonSimpleModel == null ? 0 : buttonSimpleModel.hashCode())) * 31;
        Function0<Unit> function0 = this.onCardClick;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "ThemeModel(id=" + this.id + ", label=" + this.label + ", illustration=" + this.illustration + ", tags=" + this.tags + ", isEnabled=" + this.isEnabled + ", cta=" + this.cta + ", onCardClick=" + this.onCardClick + ")";
    }

    public ThemeModel(String id, String label, int i, List<Tag> tags, boolean z, ButtonSimpleModel buttonSimpleModel, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.id = id;
        this.label = label;
        this.illustration = i;
        this.tags = tags;
        this.isEnabled = z;
        this.cta = buttonSimpleModel;
        this.onCardClick = function0;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getIllustration() {
        return this.illustration;
    }

    public /* synthetic */ ThemeModel(String str, String str2, int i, List list, boolean z, ButtonSimpleModel buttonSimpleModel, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? null : buttonSimpleModel, (i2 & 64) != 0 ? null : function0);
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final ButtonSimpleModel getCta() {
        return this.cta;
    }

    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }
}
