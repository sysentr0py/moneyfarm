package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallToActionModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003JW\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "Lcom/moneyfarm/ds/composables/models/CallToActionModel;", "label", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "isLoading", "icon", "Lcom/moneyfarm/ds/composables/models/ButtonIcon;", RRWebVideoEvent.JsonKeys.SIZE, "Lcom/moneyfarm/ds/composables/ButtonSimpleSize;", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;ZZLcom/moneyfarm/ds/composables/models/ButtonIcon;Lcom/moneyfarm/ds/composables/ButtonSimpleSize;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getEnabled", "()Z", "getIcon", "()Lcom/moneyfarm/ds/composables/models/ButtonIcon;", "getSize", "()Lcom/moneyfarm/ds/composables/ButtonSimpleSize;", "getStyle", "()Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ButtonSimpleModel implements CallToActionModel {
    public static final int $stable = 0;
    private final boolean enabled;
    private final ButtonIcon icon;
    private final boolean isLoading;
    private final String label;
    private final Function0<Unit> onClick;
    private final ButtonSimpleSize size;
    private final ButtonSimpleStyle style;

    public static /* synthetic */ ButtonSimpleModel copy$default(ButtonSimpleModel buttonSimpleModel, String str, boolean z, boolean z2, ButtonIcon buttonIcon, ButtonSimpleSize buttonSimpleSize, ButtonSimpleStyle buttonSimpleStyle, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buttonSimpleModel.label;
        }
        if ((i & 2) != 0) {
            z = buttonSimpleModel.enabled;
        }
        if ((i & 4) != 0) {
            z2 = buttonSimpleModel.isLoading;
        }
        if ((i & 8) != 0) {
            buttonIcon = buttonSimpleModel.icon;
        }
        if ((i & 16) != 0) {
            buttonSimpleSize = buttonSimpleModel.size;
        }
        if ((i & 32) != 0) {
            buttonSimpleStyle = buttonSimpleModel.style;
        }
        if ((i & 64) != 0) {
            function0 = buttonSimpleModel.onClick;
        }
        ButtonSimpleStyle buttonSimpleStyle2 = buttonSimpleStyle;
        Function0 function02 = function0;
        ButtonSimpleSize buttonSimpleSize2 = buttonSimpleSize;
        boolean z3 = z2;
        return buttonSimpleModel.copy(str, z, z3, buttonIcon, buttonSimpleSize2, buttonSimpleStyle2, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component4, reason: from getter */
    public final ButtonIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final ButtonSimpleSize getSize() {
        return this.size;
    }

    /* renamed from: component6, reason: from getter */
    public final ButtonSimpleStyle getStyle() {
        return this.style;
    }

    public final Function0<Unit> component7() {
        return this.onClick;
    }

    public final ButtonSimpleModel copy(String label, boolean enabled, boolean isLoading, ButtonIcon icon, ButtonSimpleSize size, ButtonSimpleStyle style, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new ButtonSimpleModel(label, enabled, isLoading, icon, size, style, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonSimpleModel)) {
            return false;
        }
        ButtonSimpleModel buttonSimpleModel = (ButtonSimpleModel) other;
        return Intrinsics.areEqual(this.label, buttonSimpleModel.label) && this.enabled == buttonSimpleModel.enabled && this.isLoading == buttonSimpleModel.isLoading && Intrinsics.areEqual(this.icon, buttonSimpleModel.icon) && Intrinsics.areEqual(this.size, buttonSimpleModel.size) && Intrinsics.areEqual(this.style, buttonSimpleModel.style) && Intrinsics.areEqual(this.onClick, buttonSimpleModel.onClick);
    }

    public int hashCode() {
        int hashCode = ((((this.label.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        ButtonIcon buttonIcon = this.icon;
        return ((((((hashCode + (buttonIcon == null ? 0 : buttonIcon.hashCode())) * 31) + this.size.hashCode()) * 31) + this.style.hashCode()) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "ButtonSimpleModel(label=" + this.label + ", enabled=" + this.enabled + ", isLoading=" + this.isLoading + ", icon=" + this.icon + ", size=" + this.size + ", style=" + this.style + ", onClick=" + this.onClick + ")";
    }

    public ButtonSimpleModel(String label, boolean z, boolean z2, ButtonIcon buttonIcon, ButtonSimpleSize size, ButtonSimpleStyle style, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.enabled = z;
        this.isLoading = z2;
        this.icon = buttonIcon;
        this.size = size;
        this.style = style;
        this.onClick = onClick;
    }

    @Override // com.moneyfarm.ds.composables.models.CallToActionModel
    public String getLabel() {
        return this.label;
    }

    @Override // com.moneyfarm.ds.composables.models.CallToActionModel
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.moneyfarm.ds.composables.models.CallToActionModel
    public boolean isLoading() {
        return this.isLoading;
    }

    @Override // com.moneyfarm.ds.composables.models.CallToActionModel
    public ButtonIcon getIcon() {
        return this.icon;
    }

    public /* synthetic */ ButtonSimpleModel(String str, boolean z, boolean z2, ButtonIcon buttonIcon, ButtonSimpleSize.Default r13, ButtonSimpleStyle.Primary primary, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : buttonIcon, (i & 16) != 0 ? ButtonSimpleSize.Default.INSTANCE : r13, (i & 32) != 0 ? ButtonSimpleStyle.Primary.INSTANCE : primary, function0);
    }

    public final ButtonSimpleSize getSize() {
        return this.size;
    }

    public final ButtonSimpleStyle getStyle() {
        return this.style;
    }

    @Override // com.moneyfarm.ds.composables.models.CallToActionModel
    public Function0<Unit> getOnClick() {
        return this.onClick;
    }
}
