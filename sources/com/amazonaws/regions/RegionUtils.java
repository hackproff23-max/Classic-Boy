package com.amazonaws.regions;

import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import d.a.a.a.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RegionUtils {
    public static final Log log = LogFactory.getLog("com.amazonaws.request");
    public static List<Region> regions;

    public static Region getRegion(String str) {
        for (Region region : getRegions()) {
            if (region.getName().equals(str)) {
                return region;
            }
        }
        return null;
    }

    public static Region getRegionByEndpoint(String str) {
        String host = getUriByEndpoint(str).getHost();
        for (Region region : getRegions()) {
            Iterator<String> it = region.getServiceEndpoints().values().iterator();
            while (it.hasNext()) {
                if (getUriByEndpoint(it.next()).getHost().equals(host)) {
                    return region;
                }
            }
        }
        throw new IllegalArgumentException(a.b("No region found with any service for endpoint ", str));
    }

    public static synchronized List<Region> getRegions() {
        if (regions == null) {
            init();
        }
        return regions;
    }

    public static synchronized List<Region> getRegionsForService(String str) {
        LinkedList linkedList;
        linkedList = new LinkedList();
        for (Region region : getRegions()) {
            if (region.isServiceSupported(str)) {
                linkedList.add(region);
            }
        }
        return linkedList;
    }

    public static URI getUriByEndpoint(String str) {
        try {
            URI uri = new URI(str);
            if (uri.getHost() != null) {
                return uri;
            }
            return new URI("http://" + str);
        } catch (URISyntaxException e2) {
            StringBuilder sbA = a.a("Unable to parse service endpoint: ");
            sbA.append(e2.getMessage());
            throw new RuntimeException(sbA.toString());
        }
    }

    public static synchronized void init() {
        if (System.getProperty(SDKGlobalConfiguration.REGIONS_FILE_OVERRIDE_SYSTEM_PROPERTY) != null) {
            try {
                loadRegionsFromOverrideFile();
            } catch (FileNotFoundException e2) {
                throw new RuntimeException("Couldn't find regions override file specified", e2);
            }
        }
        if (regions == null) {
            initSDKRegions();
        }
        if (regions == null) {
            throw new RuntimeException("Failed to initialize the regions.");
        }
    }

    public static void initRegions(InputStream inputStream) {
        try {
            regions = new RegionMetadataParser().parseRegionMetadata(inputStream);
        } catch (Exception e2) {
            log.warn("Failed to parse regional endpoints", e2);
        }
    }

    public static void initSDKRegions() {
        if (log.isDebugEnabled()) {
            log.debug("Initializing the regions with default regions");
        }
        regions = RegionDefaults.getRegions();
    }

    public static void loadRegionsFromOverrideFile() {
        String property = System.getProperty(SDKGlobalConfiguration.REGIONS_FILE_OVERRIDE_SYSTEM_PROPERTY);
        if (log.isDebugEnabled()) {
            log.debug("Using local override of the regions file (" + property + ") to initiate regions data...");
        }
        initRegions(new FileInputStream(new File(property)));
    }
}
