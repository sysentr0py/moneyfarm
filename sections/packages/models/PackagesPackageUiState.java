package com.moneyfarm.sections.packages.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.models.Tag;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackagesPackageUiState.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u000201Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\tHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0003J\t\u0010)\u001a\u00020\u0011HÆ\u0003Ju\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0006HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState;", "", "title", "", "subtitle", "iconRes", "", "benefitsTitle", "benefits", "", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Benefit;", "faqsTitle", "faqs", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq;", "tags", "Lcom/moneyfarm/ds/composables/models/Tag;", "packageType", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/packages/PackageType;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIconRes", "()I", "getBenefitsTitle", "getBenefits", "()Ljava/util/List;", "getFaqsTitle", "getFaqs", "getTags", "getPackageType", "()Lcom/moneyfarm/domain/entities/packages/PackageType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Benefit", "Faq", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PackagesPackageUiState {
    public static final int $stable = 8;
    private final List<Benefit> benefits;
    private final String benefitsTitle;
    private final List<Faq> faqs;
    private final String faqsTitle;
    private final int iconRes;
    private final PackageType packageType;
    private final String subtitle;
    private final List<Tag> tags;
    private final String title;

    public static /* synthetic */ PackagesPackageUiState copy$default(PackagesPackageUiState packagesPackageUiState, String str, String str2, int i, String str3, List list, String str4, List list2, List list3, PackageType packageType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packagesPackageUiState.title;
        }
        if ((i2 & 2) != 0) {
            str2 = packagesPackageUiState.subtitle;
        }
        if ((i2 & 4) != 0) {
            i = packagesPackageUiState.iconRes;
        }
        if ((i2 & 8) != 0) {
            str3 = packagesPackageUiState.benefitsTitle;
        }
        if ((i2 & 16) != 0) {
            list = packagesPackageUiState.benefits;
        }
        if ((i2 & 32) != 0) {
            str4 = packagesPackageUiState.faqsTitle;
        }
        if ((i2 & 64) != 0) {
            list2 = packagesPackageUiState.faqs;
        }
        if ((i2 & 128) != 0) {
            list3 = packagesPackageUiState.tags;
        }
        if ((i2 & 256) != 0) {
            packageType = packagesPackageUiState.packageType;
        }
        List list4 = list3;
        PackageType packageType2 = packageType;
        String str5 = str4;
        List list5 = list2;
        List list6 = list;
        int i3 = i;
        return packagesPackageUiState.copy(str, str2, i3, str3, list6, str5, list5, list4, packageType2);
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
    public final int getIconRes() {
        return this.iconRes;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBenefitsTitle() {
        return this.benefitsTitle;
    }

    public final List<Benefit> component5() {
        return this.benefits;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFaqsTitle() {
        return this.faqsTitle;
    }

    public final List<Faq> component7() {
        return this.faqs;
    }

    public final List<Tag> component8() {
        return this.tags;
    }

    /* renamed from: component9, reason: from getter */
    public final PackageType getPackageType() {
        return this.packageType;
    }

    public final PackagesPackageUiState copy(String title, String subtitle, int iconRes, String benefitsTitle, List<Benefit> benefits, String faqsTitle, List<? extends Faq> faqs, List<Tag> tags, PackageType packageType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(benefitsTitle, "benefitsTitle");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        Intrinsics.checkNotNullParameter(faqsTitle, "faqsTitle");
        Intrinsics.checkNotNullParameter(faqs, "faqs");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        return new PackagesPackageUiState(title, subtitle, iconRes, benefitsTitle, benefits, faqsTitle, faqs, tags, packageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesPackageUiState)) {
            return false;
        }
        PackagesPackageUiState packagesPackageUiState = (PackagesPackageUiState) other;
        return Intrinsics.areEqual(this.title, packagesPackageUiState.title) && Intrinsics.areEqual(this.subtitle, packagesPackageUiState.subtitle) && this.iconRes == packagesPackageUiState.iconRes && Intrinsics.areEqual(this.benefitsTitle, packagesPackageUiState.benefitsTitle) && Intrinsics.areEqual(this.benefits, packagesPackageUiState.benefits) && Intrinsics.areEqual(this.faqsTitle, packagesPackageUiState.faqsTitle) && Intrinsics.areEqual(this.faqs, packagesPackageUiState.faqs) && Intrinsics.areEqual(this.tags, packagesPackageUiState.tags) && this.packageType == packagesPackageUiState.packageType;
    }

    public int hashCode() {
        return (((((((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Integer.hashCode(this.iconRes)) * 31) + this.benefitsTitle.hashCode()) * 31) + this.benefits.hashCode()) * 31) + this.faqsTitle.hashCode()) * 31) + this.faqs.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.packageType.hashCode();
    }

    public String toString() {
        return "PackagesPackageUiState(title=" + this.title + ", subtitle=" + this.subtitle + ", iconRes=" + this.iconRes + ", benefitsTitle=" + this.benefitsTitle + ", benefits=" + this.benefits + ", faqsTitle=" + this.faqsTitle + ", faqs=" + this.faqs + ", tags=" + this.tags + ", packageType=" + this.packageType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackagesPackageUiState(String title, String subtitle, int i, String benefitsTitle, List<Benefit> benefits, String faqsTitle, List<? extends Faq> faqs, List<Tag> tags, PackageType packageType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(benefitsTitle, "benefitsTitle");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        Intrinsics.checkNotNullParameter(faqsTitle, "faqsTitle");
        Intrinsics.checkNotNullParameter(faqs, "faqs");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.title = title;
        this.subtitle = subtitle;
        this.iconRes = i;
        this.benefitsTitle = benefitsTitle;
        this.benefits = benefits;
        this.faqsTitle = faqsTitle;
        this.faqs = faqs;
        this.tags = tags;
        this.packageType = packageType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getBenefitsTitle() {
        return this.benefitsTitle;
    }

    public final List<Benefit> getBenefits() {
        return this.benefits;
    }

    public final String getFaqsTitle() {
        return this.faqsTitle;
    }

    public final List<Faq> getFaqs() {
        return this.faqs;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final PackageType getPackageType() {
        return this.packageType;
    }

    /* compiled from: PackagesPackageUiState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Benefit;", "", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Z)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Benefit {
        public static final int $stable = 8;
        private final boolean enabled;
        private final IconInterface icon;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ Benefit copy$default(Benefit benefit, String str, String str2, IconInterface iconInterface, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = benefit.title;
            }
            if ((i & 2) != 0) {
                str2 = benefit.subtitle;
            }
            if ((i & 4) != 0) {
                iconInterface = benefit.icon;
            }
            if ((i & 8) != 0) {
                z = benefit.enabled;
            }
            return benefit.copy(str, str2, iconInterface, z);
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
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Benefit copy(String title, String subtitle, IconInterface icon, boolean enabled) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new Benefit(title, subtitle, icon, enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Benefit)) {
                return false;
            }
            Benefit benefit = (Benefit) other;
            return Intrinsics.areEqual(this.title, benefit.title) && Intrinsics.areEqual(this.subtitle, benefit.subtitle) && Intrinsics.areEqual(this.icon, benefit.icon) && this.enabled == benefit.enabled;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.icon.hashCode()) * 31) + Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "Benefit(title=" + this.title + ", subtitle=" + this.subtitle + ", icon=" + this.icon + ", enabled=" + this.enabled + ")";
        }

        public Benefit(String title, String subtitle, IconInterface icon, boolean z) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.title = title;
            this.subtitle = subtitle;
            this.icon = icon;
            this.enabled = z;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: PackagesPackageUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq;", "", "label", "", "getLabel", "()Ljava/lang/String;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "Question", "ReadMore", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq$Question;", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq$ReadMore;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Faq {
        IconInterface getIcon();

        String getLabel();

        /* compiled from: PackagesPackageUiState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq$Question;", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq;", "label", "", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getAnswer", "icon", "Lcom/moneyfarm/ds/IconInterface;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Question implements Faq {
            public static final int $stable = 8;
            private final String answer;
            private final IconInterface icon;
            private final String label;

            public static /* synthetic */ Question copy$default(Question question, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = question.label;
                }
                if ((i & 2) != 0) {
                    str2 = question.answer;
                }
                return question.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getAnswer() {
                return this.answer;
            }

            public final Question copy(String label, String answer) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(answer, "answer");
                return new Question(label, answer);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Question)) {
                    return false;
                }
                Question question = (Question) other;
                return Intrinsics.areEqual(this.label, question.label) && Intrinsics.areEqual(this.answer, question.answer);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.answer.hashCode();
            }

            public String toString() {
                return "Question(label=" + this.label + ", answer=" + this.answer + ")";
            }

            public Question(String label, String answer) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(answer, "answer");
                this.label = label;
                this.answer = answer;
                this.icon = HugeIcons.INSTANCE.getIcon("help-circle");
            }

            public final String getAnswer() {
                return this.answer;
            }

            @Override // com.moneyfarm.sections.packages.models.PackagesPackageUiState.Faq
            public String getLabel() {
                return this.label;
            }

            @Override // com.moneyfarm.sections.packages.models.PackagesPackageUiState.Faq
            public IconInterface getIcon() {
                return this.icon;
            }
        }

        /* compiled from: PackagesPackageUiState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq$ReadMore;", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState$Faq;", "label", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getUrl", "icon", "Lcom/moneyfarm/ds/IconInterface;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ReadMore implements Faq {
            public static final int $stable = 8;
            private final IconInterface icon;
            private final String label;
            private final String url;

            public static /* synthetic */ ReadMore copy$default(ReadMore readMore, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = readMore.label;
                }
                if ((i & 2) != 0) {
                    str2 = readMore.url;
                }
                return readMore.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final ReadMore copy(String label, String url) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(url, "url");
                return new ReadMore(label, url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReadMore)) {
                    return false;
                }
                ReadMore readMore = (ReadMore) other;
                return Intrinsics.areEqual(this.label, readMore.label) && Intrinsics.areEqual(this.url, readMore.url);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.url.hashCode();
            }

            public String toString() {
                return "ReadMore(label=" + this.label + ", url=" + this.url + ")";
            }

            public ReadMore(String label, String url) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(url, "url");
                this.label = label;
                this.url = url;
                this.icon = HugeIcons.INSTANCE.getIcon("arrow-right-01");
            }

            @Override // com.moneyfarm.sections.packages.models.PackagesPackageUiState.Faq
            public String getLabel() {
                return this.label;
            }

            public final String getUrl() {
                return this.url;
            }

            @Override // com.moneyfarm.sections.packages.models.PackagesPackageUiState.Faq
            public IconInterface getIcon() {
                return this.icon;
            }
        }
    }
}
