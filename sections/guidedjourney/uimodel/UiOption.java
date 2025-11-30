package com.moneyfarm.sections.guidedjourney.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.sections.guidedjourney.shared.OptionStyle;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiOption.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiOption;", "", "id", "", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;", "title", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "callback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;", "getTitle", "getSubtitle", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getTags", "()Ljava/util/List;", "getCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiOption {
    public static final int $stable = 8;
    private final Function0<Unit> callback;
    private final IconInterface icon;
    private final String id;
    private final OptionStyle style;
    private final String subtitle;
    private final List<Tag> tags;
    private final String title;

    public static /* synthetic */ UiOption copy$default(UiOption uiOption, String str, OptionStyle optionStyle, String str2, String str3, IconInterface iconInterface, List list, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uiOption.id;
        }
        if ((i & 2) != 0) {
            optionStyle = uiOption.style;
        }
        if ((i & 4) != 0) {
            str2 = uiOption.title;
        }
        if ((i & 8) != 0) {
            str3 = uiOption.subtitle;
        }
        if ((i & 16) != 0) {
            iconInterface = uiOption.icon;
        }
        if ((i & 32) != 0) {
            list = uiOption.tags;
        }
        if ((i & 64) != 0) {
            function0 = uiOption.callback;
        }
        List list2 = list;
        Function0 function02 = function0;
        IconInterface iconInterface2 = iconInterface;
        String str4 = str2;
        return uiOption.copy(str, optionStyle, str4, str3, iconInterface2, list2, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final OptionStyle getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component5, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    public final List<Tag> component6() {
        return this.tags;
    }

    public final Function0<Unit> component7() {
        return this.callback;
    }

    public final UiOption copy(String id, OptionStyle style, String title, String subtitle, IconInterface icon, List<Tag> tags, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new UiOption(id, style, title, subtitle, icon, tags, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiOption)) {
            return false;
        }
        UiOption uiOption = (UiOption) other;
        return Intrinsics.areEqual(this.id, uiOption.id) && this.style == uiOption.style && Intrinsics.areEqual(this.title, uiOption.title) && Intrinsics.areEqual(this.subtitle, uiOption.subtitle) && Intrinsics.areEqual(this.icon, uiOption.icon) && Intrinsics.areEqual(this.tags, uiOption.tags) && Intrinsics.areEqual(this.callback, uiOption.callback);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.style.hashCode()) * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IconInterface iconInterface = this.icon;
        int hashCode4 = (hashCode3 + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
        List<Tag> list = this.tags;
        return ((hashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.callback.hashCode();
    }

    public String toString() {
        return "UiOption(id=" + this.id + ", style=" + this.style + ", title=" + this.title + ", subtitle=" + this.subtitle + ", icon=" + this.icon + ", tags=" + this.tags + ", callback=" + this.callback + ")";
    }

    public UiOption(String id, OptionStyle style, String str, String str2, IconInterface iconInterface, List<Tag> list, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.id = id;
        this.style = style;
        this.title = str;
        this.subtitle = str2;
        this.icon = iconInterface;
        this.tags = list;
        this.callback = callback;
    }

    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final OptionStyle getStyle() {
        return this.style;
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
