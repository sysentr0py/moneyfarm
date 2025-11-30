package com.moneyfarm.domain.products;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.chip.ChipGroup;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.databinding.ScreenProductIntroPerformanceBottomSheetBinding;
import com.moneyfarm.databinding.ScreenProductIntroPerformanceBottomSheetSourceItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.InfoSmallCard;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.models.ImageModel;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: ProductUtils.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003456B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001a\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00120\u001dJ\u001a\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 *\b\u0012\u0004\u0012\u00020!0 H\u0002J\u001c\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 JG\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011JG\u0010+\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0014\u0010,\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010-\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0016\u0010.\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203¨\u00067"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils;", "", "<init>", "()V", "toListItemCheck", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "toListItemCheck-8oVXiN0", "(Ljava/lang/String;)Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "getInfoMediumCardItemCheck", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "titleKey", "getInfoMediumCardItemCheck-8oVXiN0", "(Ljava/lang/String;)Lcom/moneyfarm/ui/InfoMediumCard$Item;", "getConsultantActionCard", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "onLinkClick", "Lkotlin/Function0;", "", "getConsultantActionCardForExplore", "getConsultantActionCardForPortfolioPreview", "getDedicatedConsultantActionCard", "context", "Landroid/content/Context;", "consultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "getConsultantCardXo", "Lcom/moneyfarm/domain/products/ProductUtils$MediumCardUiData;", "onCtaClick", "Lkotlin/Function1;", "Landroid/view/View;", "clean", "", "Lcom/moneyfarm/ui/FaqList$Item;", "getFaqs", "items", "getFaqsDiscretionary", "onItemTrack", "", "Lkotlin/ParameterName;", "name", "index", "onReadMoreTrack", "getFaqsXo", "getPackagesCard", "getPerformanceCard", "showPerformanceCardDiscretionaryBottomSheet", "content", "Lcom/moneyfarm/domain/products/ProductUtils$PerformanceCardDiscretionaryBottomSheetContent;", "getPerformanceDiscretionaryBottomSheetContent", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "InfoSmallCardUiData", "MediumCardUiData", "PerformanceCardDiscretionaryBottomSheetContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductUtils {
    public static final int $stable = 0;
    public static final ProductUtils INSTANCE = new ProductUtils();

    /* compiled from: ProductUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProductUtils() {
    }

    /* compiled from: ProductUtils.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010!\u001a\u00020\nHÆ\u0003J\u0017\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0003J\\\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData;", "", "style", "Lcom/moneyfarm/ui/InfoSmallCard$Style;", "title", "", "text", "illustration", "", "cta", "Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;", "onCardClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Lcom/moneyfarm/ui/InfoSmallCard$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;Lkotlin/jvm/functions/Function1;)V", "getStyle", "()Lcom/moneyfarm/ui/InfoSmallCard$Style;", "getTitle", "()Ljava/lang/String;", "getText", "getIllustration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCta", "()Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/moneyfarm/ui/InfoSmallCard$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;Lkotlin/jvm/functions/Function1;)Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Cta", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InfoSmallCardUiData {
        public static final int $stable = 0;
        private final Cta cta;
        private final Integer illustration;
        private final Function1<View, Unit> onCardClick;
        private final InfoSmallCard.Style style;
        private final String text;
        private final String title;

        public static /* synthetic */ InfoSmallCardUiData copy$default(InfoSmallCardUiData infoSmallCardUiData, InfoSmallCard.Style style, String str, String str2, Integer num, Cta cta, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                style = infoSmallCardUiData.style;
            }
            if ((i & 2) != 0) {
                str = infoSmallCardUiData.title;
            }
            if ((i & 4) != 0) {
                str2 = infoSmallCardUiData.text;
            }
            if ((i & 8) != 0) {
                num = infoSmallCardUiData.illustration;
            }
            if ((i & 16) != 0) {
                cta = infoSmallCardUiData.cta;
            }
            if ((i & 32) != 0) {
                function1 = infoSmallCardUiData.onCardClick;
            }
            Cta cta2 = cta;
            Function1 function12 = function1;
            return infoSmallCardUiData.copy(style, str, str2, num, cta2, function12);
        }

        /* renamed from: component1, reason: from getter */
        public final InfoSmallCard.Style getStyle() {
            return this.style;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getIllustration() {
            return this.illustration;
        }

        /* renamed from: component5, reason: from getter */
        public final Cta getCta() {
            return this.cta;
        }

        public final Function1<View, Unit> component6() {
            return this.onCardClick;
        }

        public final InfoSmallCardUiData copy(InfoSmallCard.Style style, String title, String text, Integer illustration, Cta cta, Function1<? super View, Unit> onCardClick) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new InfoSmallCardUiData(style, title, text, illustration, cta, onCardClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoSmallCardUiData)) {
                return false;
            }
            InfoSmallCardUiData infoSmallCardUiData = (InfoSmallCardUiData) other;
            return this.style == infoSmallCardUiData.style && Intrinsics.areEqual(this.title, infoSmallCardUiData.title) && Intrinsics.areEqual(this.text, infoSmallCardUiData.text) && Intrinsics.areEqual(this.illustration, infoSmallCardUiData.illustration) && Intrinsics.areEqual(this.cta, infoSmallCardUiData.cta) && Intrinsics.areEqual(this.onCardClick, infoSmallCardUiData.onCardClick);
        }

        public int hashCode() {
            int hashCode = ((this.style.hashCode() * 31) + this.title.hashCode()) * 31;
            String str = this.text;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.illustration;
            int hashCode3 = (((hashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.cta.hashCode()) * 31;
            Function1<View, Unit> function1 = this.onCardClick;
            return hashCode3 + (function1 != null ? function1.hashCode() : 0);
        }

        public String toString() {
            return "InfoSmallCardUiData(style=" + this.style + ", title=" + this.title + ", text=" + this.text + ", illustration=" + this.illustration + ", cta=" + this.cta + ", onCardClick=" + this.onCardClick + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InfoSmallCardUiData(InfoSmallCard.Style style, String title, String str, Integer num, Cta cta, Function1<? super View, Unit> function1) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.style = style;
            this.title = title;
            this.text = str;
            this.illustration = num;
            this.cta = cta;
            this.onCardClick = function1;
        }

        public /* synthetic */ InfoSmallCardUiData(InfoSmallCard.Style style, String str, String str2, Integer num, Cta cta, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num, cta, (i & 32) != 0 ? null : function1);
        }

        public final InfoSmallCard.Style getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getText() {
            return this.text;
        }

        public final Integer getIllustration() {
            return this.illustration;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final Function1<View, Unit> getOnCardClick() {
            return this.onCardClick;
        }

        /* compiled from: ProductUtils.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;", "", "style", "Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta$Style;", "label", "", "onClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta$Style;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getStyle", "()Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta$Style;", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Cta {
            public static final int $stable = 0;
            private final String label;
            private final Function1<View, Unit> onClick;
            private final Style style;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Cta copy$default(Cta cta, Style style, String str, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    style = cta.style;
                }
                if ((i & 2) != 0) {
                    str = cta.label;
                }
                if ((i & 4) != 0) {
                    function1 = cta.onClick;
                }
                return cta.copy(style, str, function1);
            }

            /* renamed from: component1, reason: from getter */
            public final Style getStyle() {
                return this.style;
            }

            /* renamed from: component2, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final Function1<View, Unit> component3() {
                return this.onClick;
            }

            public final Cta copy(Style style, String label, Function1<? super View, Unit> onClick) {
                Intrinsics.checkNotNullParameter(style, "style");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                return new Cta(style, label, onClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cta)) {
                    return false;
                }
                Cta cta = (Cta) other;
                return this.style == cta.style && Intrinsics.areEqual(this.label, cta.label) && Intrinsics.areEqual(this.onClick, cta.onClick);
            }

            public int hashCode() {
                return (((this.style.hashCode() * 31) + this.label.hashCode()) * 31) + this.onClick.hashCode();
            }

            public String toString() {
                return "Cta(style=" + this.style + ", label=" + this.label + ", onClick=" + this.onClick + ")";
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: ProductUtils.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Button", HttpHeaders.LINK, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Style {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Style[] $VALUES;
                public static final Style Button = new Style("Button", 0);
                public static final Style Link = new Style(HttpHeaders.LINK, 1);

                private static final /* synthetic */ Style[] $values() {
                    return new Style[]{Button, Link};
                }

                public static EnumEntries<Style> getEntries() {
                    return $ENTRIES;
                }

                public static Style valueOf(String str) {
                    return (Style) Enum.valueOf(Style.class, str);
                }

                public static Style[] values() {
                    return (Style[]) $VALUES.clone();
                }

                static {
                    Style[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private Style(String str, int i) {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Cta(Style style, String label, Function1<? super View, Unit> onClick) {
                Intrinsics.checkNotNullParameter(style, "style");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.style = style;
                this.label = label;
                this.onClick = onClick;
            }

            public final String getLabel() {
                return this.label;
            }

            public final Function1<View, Unit> getOnClick() {
                return this.onClick;
            }

            public final Style getStyle() {
                return this.style;
            }
        }
    }

    /* compiled from: ProductUtils.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JJ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$MediumCardUiData;", "", "title", "", "subtitle", "illustration", "", "cta", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "cardListItems", "", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIllustration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCta", "()Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "getCardListItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;Ljava/util/List;)Lcom/moneyfarm/domain/products/ProductUtils$MediumCardUiData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class MediumCardUiData {
        public static final int $stable = 8;
        private final List<InfoMediumCard.Item> cardListItems;
        private final InfoMediumCard.CallToAction cta;
        private final Integer illustration;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ MediumCardUiData copy$default(MediumCardUiData mediumCardUiData, String str, String str2, Integer num, InfoMediumCard.CallToAction callToAction, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediumCardUiData.title;
            }
            if ((i & 2) != 0) {
                str2 = mediumCardUiData.subtitle;
            }
            if ((i & 4) != 0) {
                num = mediumCardUiData.illustration;
            }
            if ((i & 8) != 0) {
                callToAction = mediumCardUiData.cta;
            }
            if ((i & 16) != 0) {
                list = mediumCardUiData.cardListItems;
            }
            List list2 = list;
            Integer num2 = num;
            return mediumCardUiData.copy(str, str2, num2, callToAction, list2);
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
        public final Integer getIllustration() {
            return this.illustration;
        }

        /* renamed from: component4, reason: from getter */
        public final InfoMediumCard.CallToAction getCta() {
            return this.cta;
        }

        public final List<InfoMediumCard.Item> component5() {
            return this.cardListItems;
        }

        public final MediumCardUiData copy(String title, String subtitle, Integer illustration, InfoMediumCard.CallToAction cta, List<InfoMediumCard.Item> cardListItems) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(cardListItems, "cardListItems");
            return new MediumCardUiData(title, subtitle, illustration, cta, cardListItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediumCardUiData)) {
                return false;
            }
            MediumCardUiData mediumCardUiData = (MediumCardUiData) other;
            return Intrinsics.areEqual(this.title, mediumCardUiData.title) && Intrinsics.areEqual(this.subtitle, mediumCardUiData.subtitle) && Intrinsics.areEqual(this.illustration, mediumCardUiData.illustration) && Intrinsics.areEqual(this.cta, mediumCardUiData.cta) && Intrinsics.areEqual(this.cardListItems, mediumCardUiData.cardListItems);
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.illustration;
            return ((((hashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.cta.hashCode()) * 31) + this.cardListItems.hashCode();
        }

        public String toString() {
            return "MediumCardUiData(title=" + this.title + ", subtitle=" + this.subtitle + ", illustration=" + this.illustration + ", cta=" + this.cta + ", cardListItems=" + this.cardListItems + ")";
        }

        public MediumCardUiData(String title, String str, Integer num, InfoMediumCard.CallToAction cta, List<InfoMediumCard.Item> cardListItems) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(cardListItems, "cardListItems");
            this.title = title;
            this.subtitle = str;
            this.illustration = num;
            this.cta = cta;
            this.cardListItems = cardListItems;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ MediumCardUiData(String str, String str2, Integer num, InfoMediumCard.CallToAction callToAction, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, r5, r6, r7);
            List list2;
            InfoMediumCard.CallToAction callToAction2;
            Integer num2;
            str2 = (i & 2) != 0 ? null : str2;
            if ((i & 4) != 0) {
                list2 = list;
                callToAction2 = callToAction;
                num2 = null;
            } else {
                list2 = list;
                callToAction2 = callToAction;
                num2 = num;
            }
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final Integer getIllustration() {
            return this.illustration;
        }

        public final InfoMediumCard.CallToAction getCta() {
            return this.cta;
        }

        public final List<InfoMediumCard.Item> getCardListItems() {
            return this.cardListItems;
        }
    }

    /* renamed from: toListItemCheck-8oVXiN0, reason: not valid java name */
    public final ActionCardListItem m11246toListItemCheck8oVXiN0(String toListItemCheck) {
        Intrinsics.checkNotNullParameter(toListItemCheck, "$this$toListItemCheck");
        return new ActionCardListItem(MfS.INSTANCE.m12700smithersCeaDx_A(toListItemCheck, new MfSParam[0]), ActionCardListItem.Style.Check.INSTANCE, null, 4, null);
    }

    /* renamed from: getInfoMediumCardItemCheck-8oVXiN0, reason: not valid java name */
    private final InfoMediumCard.Item m11245getInfoMediumCardItemCheck8oVXiN0(String titleKey) {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(titleKey, new MfSParam[0]);
        IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"));
        return new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(m11299constructorimpl), R.color.InterfaceFeedbackPositiveRegular, 8, m12700smithersCeaDx_A, null, 16, null);
    }

    public final ActionCardRow getConsultantActionCard(Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13246getConsultantCardCtaJxLJQgU(), new MfSParam[0]), onLinkClick), new ActionCardImage.Right(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_consultant)), false, 2, null), new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13271getConsultantCardTitleJxLJQgU(), new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13265getConsultantCardSubtitleJxLJQgU(), new MfSParam[0]), null, null, null, b.p, null);
    }

    public final ActionCardRow getConsultantActionCardForExplore(Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return ActionCardRow.copy$default(getConsultantActionCard(onLinkClick), null, new ActionCardImage.Left(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_consultant)), false, 2, null), null, null, null, null, null, 125, null);
    }

    public final ActionCardRow getConsultantActionCardForPortfolioPreview(Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17926getWizardComponentPortfolioPreviewSupportContactUsCtaJxLJQgU(), new MfSParam[0]), onLinkClick), new ActionCardImage.Left(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_consultant)), false, 2, null), new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17928getWizardComponentPortfolioPreviewSupportContactUsTitleJxLJQgU(), new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17927x888bf017(), new MfSParam[0]), null, null, null, b.p, null);
    }

    public final ActionCardRow getDedicatedConsultantActionCard(Context context, ConsultantEntity consultant, Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consultant, "consultant");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17585getUserConsultantCardCtaJxLJQgU(), new MfSParam[0]), onLinkClick), new ActionCardImage.Left(Illustration.Url.m11305boximpl(Illustration.Url.m11306constructorimpl(ImageModel.INSTANCE.m21347cdnImageWithId9g3H42I(context, MfSSmithersKey.INSTANCE.m12987getAdvisorsAdvisorImagePathJxLJQgU(), consultant.getId()))), false, 2, null), new ActionCardTitle.Medium(consultant.getName() + StringUtils.SPACE + consultant.getSurname(), false, 2, null), consultant.getJobTitle(), null, null, null, b.p, null);
    }

    public final MediumCardUiData getConsultantCardXo(final Function1<? super View, Unit> onCtaClick) {
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        return new MediumCardUiData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13276getConsultantCardTitleShareInvestingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13270getConsultantCardSubtitleShareInvestingJxLJQgU(), new MfSParam[0]), Integer.valueOf(com.moneyfarm.R.drawable.ic_consultant), new InfoMediumCard.CallToAction.Secondary(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13251getConsultantCardCtaShareInvestingJxLJQgU(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        }, 2, null), CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{m11245getInfoMediumCardItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m13256getConsultantCardPoints1ShareInvestingJxLJQgU()), m11245getInfoMediumCardItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m13261getConsultantCardPoints2ShareInvestingJxLJQgU()), m11245getInfoMediumCardItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m13264getConsultantCardPoints3ShareInvestingJxLJQgU())}));
    }

    private final List<FaqList.Item> clean(List<? extends FaqList.Item> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsKt.isBlank(((FaqList.Item) obj).getLabel())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public final List<FaqList.Item> getFaqs(List<? extends FaqList.Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return clean(items);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getFaqsDiscretionary$default(ProductUtils productUtils, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        return productUtils.getFaqsDiscretionary(function1, function0);
    }

    public final List<FaqList.Item> getFaqsDiscretionary(final Function1<? super Integer, Unit> onItemTrack, final Function0<Unit> onReadMoreTrack) {
        List<FaqList.Item> faqs = getFaqs(CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12798getAccountSelectionFaqsQuestion1ManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12792getAccountSelectionFaqsAnswer1ManagedPortfoliosJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsDiscretionary$lambda$3;
                faqsDiscretionary$lambda$3 = ProductUtils.getFaqsDiscretionary$lambda$3(Function1.this);
                return faqsDiscretionary$lambda$3;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12800getAccountSelectionFaqsQuestion2ManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12794getAccountSelectionFaqsAnswer2ManagedPortfoliosJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsDiscretionary$lambda$4;
                faqsDiscretionary$lambda$4 = ProductUtils.getFaqsDiscretionary$lambda$4(Function1.this);
                return faqsDiscretionary$lambda$4;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12802getAccountSelectionFaqsQuestion3ManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12796getAccountSelectionFaqsAnswer3ManagedPortfoliosJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsDiscretionary$lambda$5;
                faqsDiscretionary$lambda$5 = ProductUtils.getFaqsDiscretionary$lambda$5(Function1.this);
                return faqsDiscretionary$lambda$5;
            }
        })}));
        if (faqs != null) {
            return CollectionsKt.plus((Collection<? extends FaqList.Item.ReadMore>) faqs, new FaqList.Item.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12804getAccountSelectionFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12805getAccountSelectionFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit faqsDiscretionary$lambda$6;
                    faqsDiscretionary$lambda$6 = ProductUtils.getFaqsDiscretionary$lambda$6(Function0.this);
                    return faqsDiscretionary$lambda$6;
                }
            }));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsDiscretionary$lambda$3(Function1 function1) {
        if (function1 != null) {
            function1.invoke(1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsDiscretionary$lambda$4(Function1 function1) {
        if (function1 != null) {
            function1.invoke(2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsDiscretionary$lambda$5(Function1 function1) {
        if (function1 != null) {
            function1.invoke(3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsDiscretionary$lambda$6(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getFaqsXo$default(ProductUtils productUtils, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        return productUtils.getFaqsXo(function1, function0);
    }

    public final List<FaqList.Item> getFaqsXo(final Function1<? super Integer, Unit> onItemTrack, final Function0<Unit> onReadMoreTrack) {
        List<FaqList.Item> faqs = getFaqs(CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12799getAccountSelectionFaqsQuestion1ShareInvestingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12793getAccountSelectionFaqsAnswer1ShareInvestingJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsXo$lambda$7;
                faqsXo$lambda$7 = ProductUtils.getFaqsXo$lambda$7(Function1.this);
                return faqsXo$lambda$7;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12801getAccountSelectionFaqsQuestion2ShareInvestingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12795getAccountSelectionFaqsAnswer2ShareInvestingJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsXo$lambda$8;
                faqsXo$lambda$8 = ProductUtils.getFaqsXo$lambda$8(Function1.this);
                return faqsXo$lambda$8;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12803getAccountSelectionFaqsQuestion3ShareInvestingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12797getAccountSelectionFaqsAnswer3ShareInvestingJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqsXo$lambda$9;
                faqsXo$lambda$9 = ProductUtils.getFaqsXo$lambda$9(Function1.this);
                return faqsXo$lambda$9;
            }
        })}));
        if (faqs != null) {
            return CollectionsKt.plus((Collection<? extends FaqList.Item.ReadMore>) faqs, new FaqList.Item.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12804getAccountSelectionFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12805getAccountSelectionFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit faqsXo$lambda$10;
                    faqsXo$lambda$10 = ProductUtils.getFaqsXo$lambda$10(Function0.this);
                    return faqsXo$lambda$10;
                }
            }));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsXo$lambda$7(Function1 function1) {
        if (function1 != null) {
            function1.invoke(1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsXo$lambda$8(Function1 function1) {
        if (function1 != null) {
            function1.invoke(2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsXo$lambda$9(Function1 function1) {
        if (function1 != null) {
            function1.invoke(3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqsXo$lambda$10(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final ActionCardRow getPackagesCard(Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17472getTierInfoCardCtaJxLJQgU(), new MfSParam[0]), onLinkClick), new ActionCardImage.Right(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_packages)), false, 2, null), new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17474getTierInfoCardTitleJxLJQgU(), new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17473getTierInfoCardSubtitleJxLJQgU(), new MfSParam[0]), null, CollectionsKt.listOf((Object[]) new ActionCardListItem[]{m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m17469getTierInfoCardBullet1JxLJQgU()), m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m17470getTierInfoCardBullet2JxLJQgU()), m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m17471getTierInfoCardBullet3JxLJQgU())}), null, 80, null);
    }

    public final ActionCardRow getPerformanceCard(Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16045getPortfoliosPerformanceCardCtaManagedPortfoliosJxLJQgU(), new MfSParam[0]), onLinkClick), new ActionCardImage.Right(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_maximise_returns)), false, 2, null), new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16071getPortfoliosPerformanceCardTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16070getPortfoliosPerformanceCardSubtitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), null, CollectionsKt.listOf((Object[]) new ActionCardListItem[]{m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m16042getPortfoliosPerformanceCardBullet1ManagedPortfoliosJxLJQgU()), m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m16043getPortfoliosPerformanceCardBullet2ManagedPortfoliosJxLJQgU()), m11246toListItemCheck8oVXiN0(MfSSmithersKey.INSTANCE.m16044getPortfoliosPerformanceCardBullet3ManagedPortfoliosJxLJQgU())}), null, 80, null);
    }

    public final void showPerformanceCardDiscretionaryBottomSheet(Context context, PerformanceCardDiscretionaryBottomSheetContent content) {
        FragmentManager supportFragmentManager;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        LayoutInflater from = LayoutInflater.from(context);
        final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        ScreenProductIntroPerformanceBottomSheetBinding inflate = ScreenProductIntroPerformanceBottomSheetBinding.inflate(from);
        ChipGroup performanceBottomSheetTags = inflate.performanceBottomSheetTags;
        Intrinsics.checkNotNullExpressionValue(performanceBottomSheetTags, "performanceBottomSheetTags");
        DashboardViewHolderExtensionsKt.addTag(performanceBottomSheetTags, content.getTag());
        inflate.performanceBottomSheetMaximizedReturnsTitle.setText(content.getMaximizedReturnsTitle());
        inflate.performanceBottomSheetMaximizedReturnsSubtitle.setText(content.getMaximizedReturnsSubtitle());
        inflate.performanceBottomSheetMaximizedReturnsListTitle.setText(content.getMaximizedReturnsListTitle());
        inflate.performanceBottomSheetMaximizedReturnsList.setItems(content.getMaximizedReturnsList());
        inflate.performanceBottomSheetTrackRecordTitle.setText(content.getTrackRecordTitle());
        inflate.performanceBottomSheetTrackRecordSubtitle.setText(content.getTrackRecordSubtitle());
        MarkdownView.setText$default(inflate.performanceBottomSheetTrackRecordMarkdown, content.getTrackRecordMarkdown(), null, null, 6, null);
        LinearLayout linearLayout = inflate.performanceBottomSheetTrackRecordSource;
        for (PerformanceCardDiscretionaryBottomSheetContent.ListContent listContent : content.getTrackRecordList()) {
            ScreenProductIntroPerformanceBottomSheetSourceItemBinding inflate2 = ScreenProductIntroPerformanceBottomSheetSourceItemBinding.inflate(from);
            inflate2.performanceBottomSheetTrackRecordSourceTitle.setText(listContent.getTitle());
            inflate2.performanceBottomSheetTrackRecordSourceText.setText(listContent.getText());
            linearLayout.addView(inflate2.getRoot());
        }
        TextView textView = inflate.performanceBottomSheetTrackRecordCaption;
        Intrinsics.checkNotNull(textView);
        TextView textView2 = textView;
        String trackRecordCaption = content.getTrackRecordCaption();
        if (trackRecordCaption != null) {
            textView.setText(trackRecordCaption);
            z = true;
        } else {
            z = false;
        }
        textView2.setVisibility(z ? 0 : 8);
        ButtonSimple buttonSimple = inflate.performanceBottomSheetCta;
        ButtonSimple.setText$default(buttonSimple, content.getCta().getLabel(), false, 2, null);
        buttonSimple.setStyle(content.getCta().getStyle());
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.domain.products.ProductUtils$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetWrapContentDialog.this.dismiss();
            }
        });
        Unit unit = Unit.INSTANCE;
        NestedScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        bottomSheetWrapContentDialog.show(supportFragmentManager, root);
    }

    /* compiled from: ProductUtils.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00016Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\tHÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$PerformanceCardDiscretionaryBottomSheetContent;", "", "tag", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "maximizedReturnsTitle", "", "maximizedReturnsSubtitle", "maximizedReturnsListTitle", "maximizedReturnsList", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "trackRecordTitle", "trackRecordSubtitle", "trackRecordMarkdown", "trackRecordCaption", "trackRecordList", "Lcom/moneyfarm/domain/products/ProductUtils$PerformanceCardDiscretionaryBottomSheetContent$ListContent;", "cta", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getTag", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "getMaximizedReturnsTitle", "()Ljava/lang/String;", "getMaximizedReturnsSubtitle", "getMaximizedReturnsListTitle", "getMaximizedReturnsList", "()Ljava/util/List;", "getTrackRecordTitle", "getTrackRecordSubtitle", "getTrackRecordMarkdown", "getTrackRecordCaption", "getTrackRecordList", "getCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ListContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PerformanceCardDiscretionaryBottomSheetContent {
        public static final int $stable = 8;
        private final UiModelCta cta;
        private final List<FeatureList.Item> maximizedReturnsList;
        private final String maximizedReturnsListTitle;
        private final String maximizedReturnsSubtitle;
        private final String maximizedReturnsTitle;
        private final UiModelTag tag;
        private final String trackRecordCaption;
        private final List<ListContent> trackRecordList;
        private final String trackRecordMarkdown;
        private final String trackRecordSubtitle;
        private final String trackRecordTitle;

        public static /* synthetic */ PerformanceCardDiscretionaryBottomSheetContent copy$default(PerformanceCardDiscretionaryBottomSheetContent performanceCardDiscretionaryBottomSheetContent, UiModelTag uiModelTag, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, List list2, UiModelCta uiModelCta, int i, Object obj) {
            if ((i & 1) != 0) {
                uiModelTag = performanceCardDiscretionaryBottomSheetContent.tag;
            }
            if ((i & 2) != 0) {
                str = performanceCardDiscretionaryBottomSheetContent.maximizedReturnsTitle;
            }
            if ((i & 4) != 0) {
                str2 = performanceCardDiscretionaryBottomSheetContent.maximizedReturnsSubtitle;
            }
            if ((i & 8) != 0) {
                str3 = performanceCardDiscretionaryBottomSheetContent.maximizedReturnsListTitle;
            }
            if ((i & 16) != 0) {
                list = performanceCardDiscretionaryBottomSheetContent.maximizedReturnsList;
            }
            if ((i & 32) != 0) {
                str4 = performanceCardDiscretionaryBottomSheetContent.trackRecordTitle;
            }
            if ((i & 64) != 0) {
                str5 = performanceCardDiscretionaryBottomSheetContent.trackRecordSubtitle;
            }
            if ((i & 128) != 0) {
                str6 = performanceCardDiscretionaryBottomSheetContent.trackRecordMarkdown;
            }
            if ((i & 256) != 0) {
                str7 = performanceCardDiscretionaryBottomSheetContent.trackRecordCaption;
            }
            if ((i & 512) != 0) {
                list2 = performanceCardDiscretionaryBottomSheetContent.trackRecordList;
            }
            if ((i & 1024) != 0) {
                uiModelCta = performanceCardDiscretionaryBottomSheetContent.cta;
            }
            List list3 = list2;
            UiModelCta uiModelCta2 = uiModelCta;
            String str8 = str6;
            String str9 = str7;
            String str10 = str4;
            String str11 = str5;
            List list4 = list;
            String str12 = str2;
            return performanceCardDiscretionaryBottomSheetContent.copy(uiModelTag, str, str12, str3, list4, str10, str11, str8, str9, list3, uiModelCta2);
        }

        /* renamed from: component1, reason: from getter */
        public final UiModelTag getTag() {
            return this.tag;
        }

        public final List<ListContent> component10() {
            return this.trackRecordList;
        }

        /* renamed from: component11, reason: from getter */
        public final UiModelCta getCta() {
            return this.cta;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMaximizedReturnsTitle() {
            return this.maximizedReturnsTitle;
        }

        /* renamed from: component3, reason: from getter */
        public final String getMaximizedReturnsSubtitle() {
            return this.maximizedReturnsSubtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getMaximizedReturnsListTitle() {
            return this.maximizedReturnsListTitle;
        }

        public final List<FeatureList.Item> component5() {
            return this.maximizedReturnsList;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTrackRecordTitle() {
            return this.trackRecordTitle;
        }

        /* renamed from: component7, reason: from getter */
        public final String getTrackRecordSubtitle() {
            return this.trackRecordSubtitle;
        }

        /* renamed from: component8, reason: from getter */
        public final String getTrackRecordMarkdown() {
            return this.trackRecordMarkdown;
        }

        /* renamed from: component9, reason: from getter */
        public final String getTrackRecordCaption() {
            return this.trackRecordCaption;
        }

        public final PerformanceCardDiscretionaryBottomSheetContent copy(UiModelTag tag, String maximizedReturnsTitle, String maximizedReturnsSubtitle, String maximizedReturnsListTitle, List<FeatureList.Item> maximizedReturnsList, String trackRecordTitle, String trackRecordSubtitle, String trackRecordMarkdown, String trackRecordCaption, List<ListContent> trackRecordList, UiModelCta cta) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(maximizedReturnsTitle, "maximizedReturnsTitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsSubtitle, "maximizedReturnsSubtitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsListTitle, "maximizedReturnsListTitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsList, "maximizedReturnsList");
            Intrinsics.checkNotNullParameter(trackRecordTitle, "trackRecordTitle");
            Intrinsics.checkNotNullParameter(trackRecordSubtitle, "trackRecordSubtitle");
            Intrinsics.checkNotNullParameter(trackRecordMarkdown, "trackRecordMarkdown");
            Intrinsics.checkNotNullParameter(trackRecordList, "trackRecordList");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new PerformanceCardDiscretionaryBottomSheetContent(tag, maximizedReturnsTitle, maximizedReturnsSubtitle, maximizedReturnsListTitle, maximizedReturnsList, trackRecordTitle, trackRecordSubtitle, trackRecordMarkdown, trackRecordCaption, trackRecordList, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PerformanceCardDiscretionaryBottomSheetContent)) {
                return false;
            }
            PerformanceCardDiscretionaryBottomSheetContent performanceCardDiscretionaryBottomSheetContent = (PerformanceCardDiscretionaryBottomSheetContent) other;
            return Intrinsics.areEqual(this.tag, performanceCardDiscretionaryBottomSheetContent.tag) && Intrinsics.areEqual(this.maximizedReturnsTitle, performanceCardDiscretionaryBottomSheetContent.maximizedReturnsTitle) && Intrinsics.areEqual(this.maximizedReturnsSubtitle, performanceCardDiscretionaryBottomSheetContent.maximizedReturnsSubtitle) && Intrinsics.areEqual(this.maximizedReturnsListTitle, performanceCardDiscretionaryBottomSheetContent.maximizedReturnsListTitle) && Intrinsics.areEqual(this.maximizedReturnsList, performanceCardDiscretionaryBottomSheetContent.maximizedReturnsList) && Intrinsics.areEqual(this.trackRecordTitle, performanceCardDiscretionaryBottomSheetContent.trackRecordTitle) && Intrinsics.areEqual(this.trackRecordSubtitle, performanceCardDiscretionaryBottomSheetContent.trackRecordSubtitle) && Intrinsics.areEqual(this.trackRecordMarkdown, performanceCardDiscretionaryBottomSheetContent.trackRecordMarkdown) && Intrinsics.areEqual(this.trackRecordCaption, performanceCardDiscretionaryBottomSheetContent.trackRecordCaption) && Intrinsics.areEqual(this.trackRecordList, performanceCardDiscretionaryBottomSheetContent.trackRecordList) && Intrinsics.areEqual(this.cta, performanceCardDiscretionaryBottomSheetContent.cta);
        }

        public int hashCode() {
            int hashCode = ((((((((((((((this.tag.hashCode() * 31) + this.maximizedReturnsTitle.hashCode()) * 31) + this.maximizedReturnsSubtitle.hashCode()) * 31) + this.maximizedReturnsListTitle.hashCode()) * 31) + this.maximizedReturnsList.hashCode()) * 31) + this.trackRecordTitle.hashCode()) * 31) + this.trackRecordSubtitle.hashCode()) * 31) + this.trackRecordMarkdown.hashCode()) * 31;
            String str = this.trackRecordCaption;
            return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.trackRecordList.hashCode()) * 31) + this.cta.hashCode();
        }

        public String toString() {
            return "PerformanceCardDiscretionaryBottomSheetContent(tag=" + this.tag + ", maximizedReturnsTitle=" + this.maximizedReturnsTitle + ", maximizedReturnsSubtitle=" + this.maximizedReturnsSubtitle + ", maximizedReturnsListTitle=" + this.maximizedReturnsListTitle + ", maximizedReturnsList=" + this.maximizedReturnsList + ", trackRecordTitle=" + this.trackRecordTitle + ", trackRecordSubtitle=" + this.trackRecordSubtitle + ", trackRecordMarkdown=" + this.trackRecordMarkdown + ", trackRecordCaption=" + this.trackRecordCaption + ", trackRecordList=" + this.trackRecordList + ", cta=" + this.cta + ")";
        }

        public PerformanceCardDiscretionaryBottomSheetContent(UiModelTag tag, String maximizedReturnsTitle, String maximizedReturnsSubtitle, String maximizedReturnsListTitle, List<FeatureList.Item> maximizedReturnsList, String trackRecordTitle, String trackRecordSubtitle, String trackRecordMarkdown, String str, List<ListContent> trackRecordList, UiModelCta cta) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(maximizedReturnsTitle, "maximizedReturnsTitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsSubtitle, "maximizedReturnsSubtitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsListTitle, "maximizedReturnsListTitle");
            Intrinsics.checkNotNullParameter(maximizedReturnsList, "maximizedReturnsList");
            Intrinsics.checkNotNullParameter(trackRecordTitle, "trackRecordTitle");
            Intrinsics.checkNotNullParameter(trackRecordSubtitle, "trackRecordSubtitle");
            Intrinsics.checkNotNullParameter(trackRecordMarkdown, "trackRecordMarkdown");
            Intrinsics.checkNotNullParameter(trackRecordList, "trackRecordList");
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.tag = tag;
            this.maximizedReturnsTitle = maximizedReturnsTitle;
            this.maximizedReturnsSubtitle = maximizedReturnsSubtitle;
            this.maximizedReturnsListTitle = maximizedReturnsListTitle;
            this.maximizedReturnsList = maximizedReturnsList;
            this.trackRecordTitle = trackRecordTitle;
            this.trackRecordSubtitle = trackRecordSubtitle;
            this.trackRecordMarkdown = trackRecordMarkdown;
            this.trackRecordCaption = str;
            this.trackRecordList = trackRecordList;
            this.cta = cta;
        }

        public final UiModelTag getTag() {
            return this.tag;
        }

        public final String getMaximizedReturnsTitle() {
            return this.maximizedReturnsTitle;
        }

        public final String getMaximizedReturnsSubtitle() {
            return this.maximizedReturnsSubtitle;
        }

        public final String getMaximizedReturnsListTitle() {
            return this.maximizedReturnsListTitle;
        }

        public final List<FeatureList.Item> getMaximizedReturnsList() {
            return this.maximizedReturnsList;
        }

        public final String getTrackRecordTitle() {
            return this.trackRecordTitle;
        }

        public final String getTrackRecordSubtitle() {
            return this.trackRecordSubtitle;
        }

        public final String getTrackRecordMarkdown() {
            return this.trackRecordMarkdown;
        }

        public final String getTrackRecordCaption() {
            return this.trackRecordCaption;
        }

        public final List<ListContent> getTrackRecordList() {
            return this.trackRecordList;
        }

        public final UiModelCta getCta() {
            return this.cta;
        }

        /* compiled from: ProductUtils.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/products/ProductUtils$PerformanceCardDiscretionaryBottomSheetContent$ListContent;", "", "title", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class ListContent {
            public static final int $stable = 0;
            private final String text;
            private final String title;

            public static /* synthetic */ ListContent copy$default(ListContent listContent, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = listContent.title;
                }
                if ((i & 2) != 0) {
                    str2 = listContent.text;
                }
                return listContent.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final ListContent copy(String title, String text) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(text, "text");
                return new ListContent(title, text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ListContent)) {
                    return false;
                }
                ListContent listContent = (ListContent) other;
                return Intrinsics.areEqual(this.title, listContent.title) && Intrinsics.areEqual(this.text, listContent.text);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.text.hashCode();
            }

            public String toString() {
                return "ListContent(title=" + this.title + ", text=" + this.text + ")";
            }

            public ListContent(String title, String text) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(text, "text");
                this.title = title;
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }

    public final PerformanceCardDiscretionaryBottomSheetContent getPerformanceDiscretionaryBottomSheetContent(PlatformEntity platform) {
        char c;
        String str;
        List listOf;
        Intrinsics.checkNotNullParameter(platform, "platform");
        UiModelTag uiModelTag = new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16009getPortfolioTagManagedPortfoliosJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16056x72edf91f(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16046x1d9866bb(), new MfSParam[0]);
        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16055xec7151dd(), new MfSParam[0]);
        List listOf2 = CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16048x9f60d611(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16047x891a462d(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("chart-evaluation"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16050xb4499e52(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16049x9cc219ae(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("user-account"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16052xc9326693(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16051xb069ed2f(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("search-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16054xde1b2ed4(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16053xc411c0b0(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("pie-chart"), null, 20, null)});
        String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16068x7e203bdf(), new MfSParam[0]);
        String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16066x833d997b(), new MfSParam[0]);
        String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16067xb34e09ba(), new MfSParam[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            c = 3;
            str = null;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c = 3;
            str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16057xefc31a51(), new MfSParam[0]);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i2 == 1) {
            PerformanceCardDiscretionaryBottomSheetContent.ListContent[] listContentArr = new PerformanceCardDiscretionaryBottomSheetContent.ListContent[4];
            listContentArr[0] = new PerformanceCardDiscretionaryBottomSheetContent.ListContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16059xc9162afd(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16058x26bf3a19(), new MfSParam[0]));
            listContentArr[1] = new PerformanceCardDiscretionaryBottomSheetContent.ListContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16061xddfef33e(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16060x3a670d9a(), new MfSParam[0]));
            listContentArr[2] = new PerformanceCardDiscretionaryBottomSheetContent.ListContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16063xf2e7bb7f(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16062x4e0ee11b(), new MfSParam[0]));
            listContentArr[c] = new PerformanceCardDiscretionaryBottomSheetContent.ListContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16065x7d083c0(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16064x61b6b49c(), new MfSParam[0]));
            listOf = CollectionsKt.listOf((Object[]) listContentArr);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listOf = CollectionsKt.listOf(new PerformanceCardDiscretionaryBottomSheetContent.ListContent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16059xc9162afd(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16058x26bf3a19(), new MfSParam[0])));
        }
        return new PerformanceCardDiscretionaryBottomSheetContent(uiModelTag, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, listOf2, m12700smithersCeaDx_A4, m12700smithersCeaDx_A5, m12700smithersCeaDx_A6, str, listOf, new UiModelCta(ButtonSimple.Style.Secondary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16069x1e40a0c3(), new MfSParam[0]), null, 4, null));
    }
}
