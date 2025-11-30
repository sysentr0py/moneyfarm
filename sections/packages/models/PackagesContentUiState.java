package com.moneyfarm.sections.packages.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackagesContentUiState.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/packages/models/PackagesContentUiState;", "", "title", "", SdkVersion.JsonKeys.PACKAGES, "", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState;", "selectedPackage", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getTitle", "()Ljava/lang/String;", "getPackages", "()Ljava/util/List;", "getSelectedPackage", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PackagesContentUiState {
    public static final int $stable = 8;
    private final List<PackagesPackageUiState> packages;
    private final int selectedPackage;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackagesContentUiState copy$default(PackagesContentUiState packagesContentUiState, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packagesContentUiState.title;
        }
        if ((i2 & 2) != 0) {
            list = packagesContentUiState.packages;
        }
        if ((i2 & 4) != 0) {
            i = packagesContentUiState.selectedPackage;
        }
        return packagesContentUiState.copy(str, list, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<PackagesPackageUiState> component2() {
        return this.packages;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSelectedPackage() {
        return this.selectedPackage;
    }

    public final PackagesContentUiState copy(String title, List<PackagesPackageUiState> packages, int selectedPackage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packages, "packages");
        return new PackagesContentUiState(title, packages, selectedPackage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesContentUiState)) {
            return false;
        }
        PackagesContentUiState packagesContentUiState = (PackagesContentUiState) other;
        return Intrinsics.areEqual(this.title, packagesContentUiState.title) && Intrinsics.areEqual(this.packages, packagesContentUiState.packages) && this.selectedPackage == packagesContentUiState.selectedPackage;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.packages.hashCode()) * 31) + Integer.hashCode(this.selectedPackage);
    }

    public String toString() {
        return "PackagesContentUiState(title=" + this.title + ", packages=" + this.packages + ", selectedPackage=" + this.selectedPackage + ")";
    }

    public PackagesContentUiState(String title, List<PackagesPackageUiState> packages, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.title = title;
        this.packages = packages;
        this.selectedPackage = i;
    }

    public final List<PackagesPackageUiState> getPackages() {
        return this.packages;
    }

    public final int getSelectedPackage() {
        return this.selectedPackage;
    }

    public final String getTitle() {
        return this.title;
    }
}
