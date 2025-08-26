package com.hcl.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.entity.MusicTrack;
import com.hcl.repository.MusicTrackRepository;

@Service
public class MusicTrackService {

	@Autowired
	private MusicTrackRepository repository;
	
	public MusicTrack createMusicTrack(MusicTrack musicTrack) {
		return repository.save(musicTrack);
	}
	
	public List<MusicTrack> getAllMusicTracks() {
		return repository.findAll();
	}
	
	public void deleteMusicTrackById(Long Id) {
		repository.deleteById(Id);
	}
	
	public List<MusicTrack> getMusicTracksSortedByTitle() {
		List<MusicTrack> trackList = repository.findAll();
		return trackList.stream().sorted(Comparator.comparing(MusicTrack::getTitle)).collect(Collectors.toList());
	}
}
